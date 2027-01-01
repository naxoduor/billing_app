package com.isp.management.cambium;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.List;
import java.util.concurrent.TimeUnit;

@Service
public class CambiumDisconnectService {

    private final JdbcTemplate jdbcTemplate;
    private final String radiusSecret;

    public CambiumDisconnectService(
            JdbcTemplate jdbcTemplate,
            @Value("${isp.radius.dynamic-auth-secret}") String radiusSecret) {
        this.jdbcTemplate = jdbcTemplate;
        this.radiusSecret = radiusSecret;
    }

    public record ActiveSession(
            String username,
            String sessionId,
            String nasIp,
            String clientMac) {}

    public List<ActiveSession> getActiveSessions(String username) {
        return jdbcTemplate.query("""
            SELECT username, acctsessionid,
                   nasipaddress, callingstationid
            FROM radacct
            WHERE username = ?
              AND acctstoptime IS NULL
            """,
                (rs, rowNum) -> new ActiveSession(
                        rs.getString("username"),
                        rs.getString("acctsessionid"),
                        rs.getString("nasipaddress"),
                        rs.getString("callingstationid")
                ),
                username
        );
    }

    public void disconnectCustomer(String username) {
        List<ActiveSession> sessions = getActiveSessions(username);

        if (sessions.isEmpty()) {
            throw new IllegalStateException(
                    "No active RADIUS session found for " + username
            );
        }

        for (ActiveSession session : sessions) {
            sendDisconnect(session);
        }
    }

    private void sendDisconnect(ActiveSession session) {
        validateAttribute(session.username());
        validateAttribute(session.nasIp());
        validateAttribute(session.clientMac());

        String attributes = """
            User-Name = "%s"
            NAS-IP-Address = %s
            Calling-Station-Id = "%s"
            """.formatted(
                session.username(),
                session.nasIp(),
                session.clientMac()
        );

        Process process = null;

        try {
            process = new ProcessBuilder(
                    "radclient",
                    "-x",
                    session.nasIp() + ":3799",
                    "disconnect",
                    radiusSecret
            )
                    .redirectErrorStream(true)
                    .start();

            process.getOutputStream().write(
                    attributes.getBytes(StandardCharsets.UTF_8)
            );
            process.getOutputStream().close();

            boolean completed = process.waitFor(
                    5, TimeUnit.SECONDS
            );

            if (!completed) {
                process.destroyForcibly();
                throw new IllegalStateException(
                        "Timed out disconnecting " + session.username()
                );
            }

            String output = new String(
                    process.getInputStream().readAllBytes(),
                    StandardCharsets.UTF_8
            );

            if (!output.contains("Disconnect-ACK")) {
                throw new IllegalStateException(
                        "AP did not confirm disconnect. Response: " + output
                );
            }

        } catch (IOException e) {
            throw new IllegalStateException(
                    "Could not execute radclient", e
            );
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException(
                    "Disconnect operation interrupted", e
            );
        }
    }

    private void validateAttribute(String value) {
        if (value == null || value.isBlank()
                || value.contains("\n")
                || value.contains("\r")
                || value.contains("\"")) {
            throw new IllegalArgumentException(
                    "Invalid RADIUS attribute value"
            );
        }
    }
}
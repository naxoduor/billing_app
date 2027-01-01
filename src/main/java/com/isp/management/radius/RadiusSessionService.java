package com.isp.management.radius;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RadiusSessionService {

    private final RadiusSessionRepository repository;

    public RadiusSessionService(
            RadiusSessionRepository repository) {
        this.repository = repository;
    }

    public List<RadiusSession> getActiveSessions() {
        return repository.findByStopTimeIsNull();
    }

    public List<RadiusSession> getCustomerSessions(
            String username) {
        return repository
                .findByUsernameOrderByStartTimeDesc(username);
    }

    public long getCustomerUsage(String username) {
        Long usage = repository.getTotalUsage(username);
        return usage == null ? 0 : usage;
    }

    public long getActiveSessionCount() {
        return repository.findByStopTimeIsNull().size();
    }
}
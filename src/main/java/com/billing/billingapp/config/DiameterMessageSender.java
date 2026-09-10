package com.billing.billingapp.config;

import org.jdiameter.api.ApplicationId;
import org.jdiameter.api.Avp;
import org.jdiameter.api.AvpSet;
import org.jdiameter.api.Request;
import org.jdiameter.api.Session;
import org.jdiameter.api.SessionFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class DiameterMessageSender {

    private static final int CCR_COMMAND_CODE = 272;

    private final SessionFactory sessionFactory;

    public DiameterMessageSender(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    @Scheduled(fixedRate = 60_000)
    public void sendSampleMessage() {

        try {

            System.out.println(
                    "Sending sample Diameter message..."
            );

            ApplicationId applicationId =
                    ApplicationId.createByAuthAppId(
                            0,
                            4
                    );

            Session session =
                    sessionFactory.getNewSession();

            Request request =
                    session.createRequest(
                            CCR_COMMAND_CODE,
                            applicationId,
                            "example.com"
                    );

            AvpSet avps = request.getAvps();

            avps.addAvp(
                    Avp.SESSION_ID,
                    "test-session-" + System.currentTimeMillis(),
                    true
            );

            avps.addAvp(
                    Avp.ORIGIN_HOST,
                    "spring-diameter.example.com",
                    true
            );

            avps.addAvp(
                    Avp.ORIGIN_REALM,
                    "example.com",
                    true
            );

            avps.addAvp(
                    Avp.DESTINATION_REALM,
                    "example.com",
                    true
            );

            avps.addAvp(
                    Avp.CC_REQUEST_TYPE,
                    1,
                    true
            );

            avps.addAvp(
                    Avp.CC_REQUEST_NUMBER,
                    1,
                    true
            );

            session.send(request);

            System.out.println(
                    "Diameter CCR sent"
            );

        } catch (Exception e) {

            System.err.println(
                    "Failed to send Diameter message"
            );

            e.printStackTrace();
        }
    }
}
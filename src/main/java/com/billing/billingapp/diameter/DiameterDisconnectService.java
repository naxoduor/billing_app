package com.billing.billingapp.diameter;

import org.jdiameter.api.*;
import org.springframework.stereotype.Component;

@Component
public class DiameterDisconnectService {

    private final SessionFactory sessionFactory;

    public DiameterDisconnectService(SessionFactory sessionFactory) {
        this.sessionFactory = sessionFactory;
    }

    public void disconnectDevice(
            String sessionId,
            String destinationHost,
            String destinationRealm) throws Exception {

        ApplicationId applicationId =
                ApplicationId.createByAuthAppId(
                        0,
                        16777238
                );

        Session session =
                sessionFactory.getNewSession();

        Request request =
                session.createRequest(
                        274,              // ASR
                        applicationId,
                        destinationRealm
                );

        AvpSet avps = request.getAvps();

        avps.addAvp(
                Avp.SESSION_ID,
                sessionId,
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
                destinationRealm,
                true
        );

        avps.addAvp(
                Avp.DESTINATION_HOST,
                destinationHost,
                true
        );

        session.send(request);
    }
}
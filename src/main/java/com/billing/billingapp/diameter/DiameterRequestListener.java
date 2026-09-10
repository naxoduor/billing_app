package com.billing.billingapp.diameter;

package com.example.diameter.listener;

import org.jdiameter.api.Avp;
import org.jdiameter.api.AvpSet;
import org.jdiameter.api.NetworkReqListener;
import org.jdiameter.api.Request;
import org.jdiameter.api.Answer;

import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class DiameterRequestListener
        implements NetworkReqListener {

    private final DiameterMessageService messageService;

    public DiameterRequestListener(
            DiameterMessageService messageService) {

        this.messageService = messageService;
    }

    @Override
    public Answer processRequest(Request request) {

        DiameterMessageEntity entity =
                new DiameterMessageEntity();

        entity.setReceivedAt(Instant.now());

        entity.setRequest(true);

        entity.setCommandCode(
                request.getCommandCode());

        entity.setApplicationId(
                request.getApplicationId());

        // Session-Id
        AvpSet avps = request.getAvps();

        Avp sessionId =
                avps.getAvp(Avp.SESSION_ID);

        if (sessionId != null) {
            entity.setSessionId(
                    sessionId.getUTF8String());
        }

        // Origin-Host
        Avp originHost =
                avps.getAvp(Avp.ORIGIN_HOST);

        if (originHost != null) {
            entity.setOriginHost(
                    originHost.getDiameterIdentity());
        }

        // Origin-Realm
        Avp originRealm =
                avps.getAvp(Avp.ORIGIN_REALM);

        if (originRealm != null) {
            entity.setOriginRealm(
                    originRealm.getDiameterIdentity());
        }

        // Result-Code
        Avp resultCode =
                avps.getAvp(Avp.RESULT_CODE);

        if (resultCode != null) {
            entity.setResultCode(
                    resultCode.getInteger32());
        }

        entity.setAvps(avps.toString());

        messageService.save(entity);

        // Return Diameter Answer
        return request.createAnswer(
                2001
        );
    }
}
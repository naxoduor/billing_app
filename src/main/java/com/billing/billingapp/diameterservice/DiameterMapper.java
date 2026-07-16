package com.billing.billingapp.diameterservice;

import org.jdiameter.api.Answer;
import org.jdiameter.api.Avp;
import org.jdiameter.api.AvpSet;
import org.jdiameter.api.Request;

public class DiameterMapper {

    public static SubscriberRequest toRequest(Request request) {

        AvpSet avps = request.getAvps();

        SubscriberRequest req = new SubscriberRequest();

        req.setSessionId(request.getSessionId());

        req.setImsi(
                avps.getAvp(Avp.USER_NAME).getUTF8String()
        );

        req.setMsisdn(
                avps.getAvp(Avp.CALLING_STATION_ID)
                        .getUTF8String()
        );

        return req;
    }

    public static Answer toCCA(
            Request request,
            SubscriberResponse response) {

        Answer answer = request.createAnswer(2001);

        AvpSet avps = answer.getAvps();

        avps.addAvp(
                Avp.RESULT_CODE,
                response.getResultCode(),
                true,
                false
        );

        return answer;
    }
}
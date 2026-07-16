package com.billing.billingapp.diameterservice;


import org.jdiameter.api.Answer;
import org.jdiameter.api.Request;

public class DiameterMessageProcessor {

    private final HttpService httpService =
            new HttpService();

    public Answer process(Request diameterRequest) {

        // Diameter -> Java Model
        SubscriberRequest request =
                DiameterMapper.toRequest(diameterRequest);

        // Java Model -> REST API
        SubscriberResponse response =
                httpService.sendRequest(request);

        // REST Response -> Diameter Answer
        return DiameterMapper.toCCA(
                diameterRequest,
                response
        );
    }

}
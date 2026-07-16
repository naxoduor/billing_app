package com.billing.billingapp.diameterservice;


import org.jdiameter.api.Request;
import org.jdiameter.api.Answer;

public class DiameterServer {

    private final HttpService httpService = new HttpService();

    public void handleCCR(Request request) {

        SubscriberRequest subscriberRequest =
                DiameterMapper.toRequest(request);

        SubscriberResponse response =
                httpService.sendRequest(subscriberRequest);

        Answer answer =
                DiameterMapper.toCCA(request, response);

        request.getSession().send(answer);
    }
}
package com.billing.billingapp.diameterservice;


import org.jdiameter.api.Answer;
import org.jdiameter.api.EventListener;
import org.jdiameter.api.Request;

public class DiameterMessageReceiver
        implements EventListener<Request, Answer> {

    private final DiameterMessageProcessor processor =
            new DiameterMessageProcessor();

    @Override
    public void receivedSuccessMessage(Request request, Answer answer) {
        // Handle successful responses if acting as a Diameter client
        System.out.println("Received Diameter Answer");
    }

    @Override
    public void timeoutExpired(Request request) {

        System.out.println("Diameter timeout");
    }

    /**
     * Invoked by the Diameter stack when a request arrives.
     */
    public Answer processRequest(Request request) {

        System.out.println("Incoming Diameter Request");

        return processor.process(request);
    }
}
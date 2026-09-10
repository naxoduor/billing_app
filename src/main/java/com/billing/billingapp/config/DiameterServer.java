package com.billing.billingapp.config;

import jakarta.annotation.PostConstruct;
import org.jdiameter.api.Configuration;
import org.jdiameter.api.Network;
import org.jdiameter.api.Stack;
import org.jdiameter.server.impl.StackImpl;
import org.springframework.stereotype.Component;

import org.jdiameter.api.ApplicationId;

@Component
public class DiameterServer {

    private Stack stack;
    private Network network;

    private final DiameterRequestListener listener;

    public DiameterServer(DiameterRequestListener listener) {
        this.listener = listener;
    }

    @PostConstruct
    public void start() throws Exception {

        // Create jDiameter stack
        stack = new StackImpl();

        // Create/configure jDiameter configuration
        Configuration config = createConfiguration();

        // Initialize stack
        stack.init(config);

        // Get Diameter network
        Network network = stack.unwrap(Network.class);

        // Register listener
        network.addNetworkReqListener(
                listener,
                ApplicationId.createByAuthAppId(
                        0,
                        16777238
                )
        );

        stack.start();

        System.out.println("Diameter stack started");
    }

    private Configuration createConfiguration() {

        // TODO:
        // Create actual jDiameter Configuration here.

        return null;
    }
}
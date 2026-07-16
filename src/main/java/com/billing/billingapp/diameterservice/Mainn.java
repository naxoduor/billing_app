package com.billing.billingapp.diameterservice;


public class Main {

    public static void main(String[] args)
            throws Exception {

        TCPDiameterServer server =
                new TCPDiameterServer();

        server.start();
    }

}


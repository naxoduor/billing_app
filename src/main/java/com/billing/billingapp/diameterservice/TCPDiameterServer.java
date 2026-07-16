package com.billing.billingapp.diameterservice;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TCPDiameterServer {

    private static final int PORT = 3868;

    private final ExecutorService executor =
            Executors.newFixedThreadPool(20);

    public void start() throws IOException {

        ServerSocket serverSocket = new ServerSocket(PORT);

        System.out.println("================================");
        System.out.println("Diameter TCP Server Started");
        System.out.println("Listening on port " + PORT);
        System.out.println("================================");

        while (true) {

            Socket socket = serverSocket.accept();

            System.out.println(
                    "Client connected: "
                            + socket.getInetAddress());

            executor.submit(
                    new DiameterClientHandler(socket));
        }
    }
}
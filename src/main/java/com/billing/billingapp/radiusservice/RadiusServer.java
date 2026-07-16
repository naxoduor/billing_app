package com.billing.billingapp.radiusservice;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
public class RadiusServer {

    private final int port;

    public RadiusServer(int port) {
        this.port = port;
    }

    public void start() throws Exception {

        DatagramSocket socket =
                new DatagramSocket(port);

        byte[] buffer = new byte[4096];

        while (true) {

            DatagramPacket packet =
                    new DatagramPacket(buffer, buffer.length);

            socket.receive(packet);

            new Thread(
                    new RadiusPacketHandler(socket, packet)
            ).start();
        }

    }

}
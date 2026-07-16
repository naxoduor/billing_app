package com.billing.billingapp.diameterservice;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

public class DiameterClientHandler implements Runnable {

    private final Socket socket;

    private final DiameterMessageProcessor processor =
            new DiameterMessageProcessor();

    public DiameterClientHandler(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {

        try {

            InputStream in = socket.getInputStream();
            OutputStream out = socket.getOutputStream();

            byte[] header = new byte[20];

            while (true) {

                int read = in.read(header);

                if (read == -1)
                    break;

                System.out.println(
                        "Received Diameter Header (" +
                                read + " bytes)");

                byte[] response =
                        processor.process(header);

                out.write(response);
                out.flush();

            }

        } catch (Exception e) {

            e.printStackTrace();

        } finally {

            try {
                socket.close();
            } catch (Exception ignored) {
            }
        }
    }
}
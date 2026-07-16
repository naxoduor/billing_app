package com.billing.billingapp.diameterservice;

public class DiameterDecoder {

    public DiameterMessage decode(byte[] packet) {

        DiameterMessage message =
                new DiameterMessage();

        int version = packet[0] & 0xff;

        int length =
                ((packet[1] & 0xff) << 16) |
                        ((packet[2] & 0xff) << 8) |
                        (packet[3] & 0xff);

        int flags = packet[4] & 0xff;

        int commandCode =
                ((packet[5] & 0xff) << 16) |
                        ((packet[6] & 0xff) << 8) |
                        (packet[7] & 0xff);

        int applicationId =
                ((packet[8] & 0xff) << 24) |
                        ((packet[9] & 0xff) << 16) |
                        ((packet[10] & 0xff) << 8) |
                        (packet[11] & 0xff);

        message.setVersion(version);
        message.setLength(length);
        message.setFlags(flags);
        message.setCommandCode(commandCode);
        message.setApplicationId(applicationId);

        return message;
    }
}
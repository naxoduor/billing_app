package com.billing.billingapp.diameterservice;


public class DiameterMessageProcessor {

    private final HttpService http =
            new HttpService();

    public byte[] process(byte[] diameterPacket)
            throws Exception {

        DiameterDecoder decoder =
                new DiameterDecoder();

        DiameterMessage message =
                decoder.decode(diameterPacket);

        System.out.println(
                "Command Code : "
                        + message.getCommandCode());

        String json =
                DiameterMapper.toJson(message);

        String response =
                http.post(json);

        DiameterEncoder encoder =
                new DiameterEncoder();

        return encoder.encode(response);

    }

}
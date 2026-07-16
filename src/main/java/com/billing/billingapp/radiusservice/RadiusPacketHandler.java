package com.billing.billingapp.radiusservice;

import com.example.adapter.http.HttpClientService;
import com.example.adapter.http.HttpRequestData;
import com.example.adapter.http.HttpResponseData;
import com.example.adapter.mapper.HttpToRadiusMapper;
import com.example.adapter.mapper.RadiusToHttpMapper;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
public class RadiusPacketHandler implements Runnable {

    private final DatagramSocket socket;
    private final DatagramPacket packet;

    public RadiusPacketHandler(
            DatagramSocket socket,
            DatagramPacket packet) {

        this.socket = socket;
        this.packet = packet;
    }

    @Override
    public void run() {

        try {

            RadiusRequest request =
                    RadiusDecoder.decode(packet);

            HttpRequestData httpRequest =
                    RadiusToHttpMapper.map(request);

            HttpResponseData httpResponse =
                    HttpClientService.send(httpRequest);

            RadiusResponse radiusResponse =
                    HttpToRadiusMapper.map(httpResponse);

            byte[] response =
                    RadiusEncoder.encode(radiusResponse);

            DatagramPacket reply =
                    new DatagramPacket(
                            response,
                            response.length,
                            packet.getAddress(),
                            packet.getPort());

            socket.send(reply);

        } catch (Exception ex) {
            ex.printStackTrace();
        }

    }
}
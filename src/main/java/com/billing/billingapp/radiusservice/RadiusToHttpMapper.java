package com.billing.billingapp.radiusservice;

import com.example.adapter.http.HttpRequestData;
import com.example.adapter.radius.RadiusRequest;
public class RadiusToHttpMapper {

    public static HttpRequestData map(
            RadiusRequest request) {

        HttpRequestData data =
                new HttpRequestData();

        data.setUsername(request.getUsername());
        data.setPassword(request.getPassword());
        data.setNasIp(request.getNasIp());
        data.setMac(request.getCallingStationId());

        return data;
    }

}
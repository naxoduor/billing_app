package com.billing.billingapp.radiusservice;

import com.exampHttpResponseData;
import com.example.adapter.radius.RadiusResponse;
public class HttpToRadiusMapper {

    public static RadiusResponse map(
            HttpResponseData response) {

        RadiusResponse radius =
                new RadiusResponse();

        if(response.isAuthenticated()) {

            radius.setCode(2); // Access-Accept

        } else {

            radius.setCode(3); // Access-Reject

        }

        radius.setReplyMessage(
                response.getReplyMessage());

        radius.setSessionTimeout(
                response.getSessionTimeout());

        return radius;
    }

}
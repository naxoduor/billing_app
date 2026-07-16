package com.billing.billingapp.radiusservice;


import com.fasterxml.jackson.databind.ObjectMapper;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse
public class HttpClientService {

    private static final HttpClient client =
            HttpClient.newHttpClient();

    public static HttpResponseData send(
            HttpRequestData request)
            throws Exception {

        ObjectMapper mapper =
                new ObjectMapper();

        String json =
                mapper.writeValueAsString(request);

        HttpRequest httpRequest =
                HttpRequest.newBuilder()
                        .uri(new URI("http://localhost:8080/api/auth"))
                        .POST(HttpRequest.BodyPublishers.ofString(json))
                        .header("Content-Type","application/json")
                        .build();

        HttpResponse<String> response =
                client.send(
                        httpRequest,
                        HttpResponse.BodyHandlers.ofString());

        return mapper.readValue(
                response.body(),
                HttpResponseData.class);
    }

}
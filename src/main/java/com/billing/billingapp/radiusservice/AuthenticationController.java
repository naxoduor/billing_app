package com.billing.billingapp.radiusservice;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class AuthenticationController {

    @PostMapping("/auth")
    public AuthenticationResponse authenticate(
            @RequestBody AuthenticationRequest request) {

        AuthenticationResponse response =
                new AuthenticationResponse();

        if("admin".equals(request.getUsername())
                && "password".equals(request.getPassword())) {

            response.setAuthenticated(true);
            response.setReplyMessage("Login successful");
            response.setSessionTimeout(3600);

        } else {

            response.setAuthenticated(false);
            response.setReplyMessage("Invalid credentials");

        }

        return response;
    }
}
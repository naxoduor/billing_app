package com.isp.management.cambium;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/network")
public class CustomerDisconnectController {

    private final CambiumDisconnectService disconnectService;

    public CustomerDisconnectController(
            CambiumDisconnectService disconnectService) {
        this.disconnectService = disconnectService;
    }

    @PostMapping("/customers/{username}/disconnect")
    public ResponseEntity<String> disconnect(
            @PathVariable String username) {

        disconnectService.disconnectCustomer(username);

        return ResponseEntity.ok(
                "Disconnect request acknowledged for " + username
        );
    }
}
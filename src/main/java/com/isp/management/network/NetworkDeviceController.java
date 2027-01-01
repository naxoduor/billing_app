package com.isp.management.network;

import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/network/devices")
public class NetworkDeviceController {

    private final CambiumService cambiumService;

    public NetworkDeviceController(
            CambiumService cambiumService) {
        this.cambiumService = cambiumService;
    }

    @GetMapping
    public List<NetworkDevice> getDevices() {
        return cambiumService.getDevices();
    }

    @PostMapping
    public NetworkDevice register(
            @RequestBody NetworkDevice device) {
        return cambiumService.registerDevice(device);
    }

    @PostMapping("/{id}/check")
    public NetworkDevice check(
            @PathVariable Long id) {
        return cambiumService.checkDevice(id);
    }
}
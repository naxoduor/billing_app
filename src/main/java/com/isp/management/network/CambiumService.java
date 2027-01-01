package com.isp.management.network;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CambiumService {

    private final NetworkDeviceRepository repository;
    private final SnmpService snmpService;

    public CambiumService(
            NetworkDeviceRepository repository,
            SnmpService snmpService) {
        this.repository = repository;
        this.snmpService = snmpService;
    }

    public List<NetworkDevice> getDevices() {
        return repository.findAll();
    }

    @Transactional
    public NetworkDevice registerDevice(
            NetworkDevice device) {
        return repository.save(device);
    }

    public String getDeviceInformation(
            Long deviceId,
            String community) throws Exception {

        NetworkDevice device = repository.findById(deviceId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Device not found"
                        )
                );

        return snmpService.getSystemDescription(
                device.getIpAddress(),
                community
        );
    }

    @Transactional
    public NetworkDevice checkDevice(Long deviceId) {

        NetworkDevice device = repository.findById(deviceId)
                .orElseThrow(() ->
                        new IllegalArgumentException(
                                "Device not found"
                        )
                );

        try {
            snmpService.getSystemDescription(
                    device.getIpAddress(),
                    getCommunityForDevice(device)
            );

            device.setStatus(
                    NetworkDevice.DeviceStatus.ONLINE
            );

            device.setLastSeen(LocalDateTime.now());

        } catch (Exception e) {

            device.setStatus(
                    NetworkDevice.DeviceStatus.OFFLINE
            );
        }

        return repository.save(device);
    }

    private String getCommunityForDevice(
            NetworkDevice device) {
        // Replace with a secure credential provider.
        return "CHANGE_THIS_COMMUNITY";
    }
}
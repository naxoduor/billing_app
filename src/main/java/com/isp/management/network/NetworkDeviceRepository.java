package com.isp.management.network;

import org.springframework.data.jpa.repository.JpaRepository;

public interface NetworkDeviceRepository
        extends JpaRepository<NetworkDevice, Long> {
}
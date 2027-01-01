package com.isp.management.dashboard;

import com.isp.management.customers.Customer;
import com.isp.management.customers.CustomerRepository;
import com.isp.management.radius.RadiusSessionService;
import com.isp.management.billing.Subscription;
import com.isp.management.billing.SubscriptionRepository;
import com.isp.management.network.NetworkDevice;
import com.isp.management.network.NetworkDeviceRepository;

import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final CustomerRepository customers;
    private final SubscriptionRepository subscriptions;
    private final RadiusSessionService radius;
    private final NetworkDeviceRepository devices;

    public DashboardController(
            CustomerRepository customers,
            SubscriptionRepository subscriptions,
            RadiusSessionService radius,
            NetworkDeviceRepository devices) {

        this.customers = customers;
        this.subscriptions = subscriptions;
        this.radius = radius;
        this.devices = devices;
    }

    @GetMapping("/summary")
    public Map<String, Object> summary() {

        return Map.of(
                "totalCustomers",
                customers.count(),

                "activeCustomers",
                customers.countByStatus(
                        Customer.CustomerStatus.ACTIVE
                ),

                "suspendedCustomers",
                customers.countByStatus(
                        Customer.CustomerStatus.SUSPENDED
                ),

                "activeSessions",
                radius.getActiveSessionCount(),

                "activeSubscriptions",
                subscriptions.countByStatus(
                        Subscription.SubscriptionStatus.ACTIVE
                ),

                "expiredSubscriptions",
                subscriptions.countByStatus(
                        Subscription.SubscriptionStatus.EXPIRED
                ),

                "totalDevices",
                devices.count(),

                "onlineDevices",
                devices.countByStatus(
                        NetworkDevice.DeviceStatus.ONLINE
                ),

                "offlineDevices",
                devices.countByStatus(
                        NetworkDevice.DeviceStatus.OFFLINE
                )
        );
    }
}
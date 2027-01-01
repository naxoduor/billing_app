package com.isp.management.radius;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "radacct")
public class RadiusSession {

    @Id
    @Column(name = "radacctid")
    private Long id;

    @Column(name = "username")
    private String username;

    @Column(name = "acctsessionid")
    private String sessionId;

    @Column(name = "nasipaddress")
    private String nasIpAddress;

    @Column(name = "framedipaddress")
    private String framedIpAddress;

    @Column(name = "callingstationid")
    private String callingStationId;

    @Column(name = "acctstarttime")
    private LocalDateTime startTime;

    @Column(name = "acctupdatetime")
    private LocalDateTime updateTime;

    @Column(name = "acctstoptime")
    private LocalDateTime stopTime;

    @Column(name = "acctinputoctets")
    private Long inputOctets;

    @Column(name = "acctoutputoctets")
    private Long outputOctets;

    public Long getId() { return id; }
    public String getUsername() { return username; }
    public String getSessionId() { return sessionId; }
    public String getNasIpAddress() { return nasIpAddress; }
    public String getFramedIpAddress() { return framedIpAddress; }
    public String getCallingStationId() { return callingStationId; }
    public LocalDateTime getStartTime() { return startTime; }
    public LocalDateTime getUpdateTime() { return updateTime; }
    public LocalDateTime getStopTime() { return stopTime; }
    public Long getInputOctets() { return inputOctets; }
    public Long getOutputOctets() { return outputOctets; }
}
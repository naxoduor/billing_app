package com.billing.billingapp.diameter;

import jakarta.persistence.*;

import java.time.Instant;

@Entity
@Table(name = "diameter_messages")
public class DiameterMessageEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Instant receivedAt;

    private String originHost;

    private String originRealm;

    private String sessionId;

    private Integer commandCode;

    private Integer applicationId;

    private Boolean request;

    private Integer resultCode;

    @Column(columnDefinition = "TEXT")
    private String avps;

    public Long getId() {
        return id;
    }

    public Instant getReceivedAt() {
        return receivedAt;
    }

    public void setReceivedAt(Instant receivedAt) {
        this.receivedAt = receivedAt;
    }

    public String getOriginHost() {
        return originHost;
    }

    public void setOriginHost(String originHost) {
        this.originHost = originHost;
    }

    public String getOriginRealm() {
        return originRealm;
    }

    public void setOriginRealm(String originRealm) {
        this.originRealm = originRealm;
    }

    public String getSessionId() {
        return sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public Integer getCommandCode() {
        return commandCode;
    }

    public void setCommandCode(Integer commandCode) {
        this.commandCode = commandCode;
    }

    public Integer getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(Integer applicationId) {
        this.applicationId = applicationId;
    }

    public Boolean getRequest() {
        return request;
    }

    public void setRequest(Boolean request) {
        this.request = request;
    }

    public Integer getResultCode() {
        return resultCode;
    }

    public void setResultCode(Integer resultCode) {
        this.resultCode = resultCode;
    }

    public String getAvps() {
        return avps;
    }

    public void setAvps(String avps) {
        this.avps = avps;
    }
}
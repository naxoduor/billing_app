package com.billing.billingapp.diameterservice;

import java.util.ArrayList;
import java.util.List;

public class DiameterMessage {

    private int version;
    private int length;
    private int flags;
    private int commandCode;
    private int applicationId;
    private long hopByHopIdentifier;
    private long endToEndIdentifier;

    private List<DiameterAVP> avps = new ArrayList<>();

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getLength() {
        return length;
    }

    public void setLength(int length) {
        this.length = length;
    }

    public int getFlags() {
        return flags;
    }

    public void setFlags(int flags) {
        this.flags = flags;
    }

    public int getCommandCode() {
        return commandCode;
    }

    public void setCommandCode(int commandCode) {
        this.commandCode = commandCode;
    }

    public int getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(int applicationId) {
        this.applicationId = applicationId;
    }

    public long getHopByHopIdentifier() {
        return hopByHopIdentifier;
    }

    public void setHopByHopIdentifier(long hopByHopIdentifier) {
        this.hopByHopIdentifier = hopByHopIdentifier;
    }

    public long getEndToEndIdentifier() {
        return endToEndIdentifier;
    }

    public void setEndToEndIdentifier(long endToEndIdentifier) {
        this.endToEndIdentifier = endToEndIdentifier;
    }

    public List<DiameterAVP> getAvps() {
        return avps;
    }

    public void setAvps(List<DiameterAVP> avps) {
        this.avps = avps;
    }

    @Override
    public String toString() {
        return "DiameterMessage{" +
                "version=" + version +
                ", length=" + length +
                ", flags=" + flags +
                ", commandCode=" + commandCode +
                ", applicationId=" + applicationId +
                ", hopByHopIdentifier=" + hopByHopIdentifier +
                ", endToEndIdentifier=" + endToEndIdentifier +
                ", avps=" + avps +
                '}';
    }
}
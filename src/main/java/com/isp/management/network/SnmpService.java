package com.isp.management.network;

import org.snmp4j.*;
import org.snmp4j.event.ResponseEvent;
import org.snmp4j.smi.*;
import org.snmp4j.transport.DefaultUdpTransportMapping;
import org.snmp4j.mp.SnmpConstants;

import org.springframework.stereotype.Service;

import java.io.IOException;

@Service
public class SnmpService {

    public String getSystemDescription(
            String ipAddress,
            String community) throws IOException {

        TransportMapping<UdpAddress> transport =
                new DefaultUdpTransportMapping();

        try (Snmp snmp = new Snmp(transport)) {

            transport.listen();

            CommunityTarget<UdpAddress> target =
                    new CommunityTarget<>();

            target.setCommunity(
                    new OctetString(community)
            );

            target.setAddress(
                    new UdpAddress(ipAddress + "/161")
            );

            target.setRetries(2);
            target.setTimeout(3000);
            target.setVersion(SnmpConstants.version2c);

            PDU request = new PDU();

            request.add(new VariableBinding(
                    new OID("1.3.6.1.2.1.1.1.0")
            ));

            request.setType(PDU.GET);

            ResponseEvent<UdpAddress> response =
                    snmp.send(request, target);

            if (response == null ||
                    response.getResponse() == null) {
                throw new IOException(
                        "No SNMP response from " + ipAddress
                );
            }

            PDU result = response.getResponse();

            if (result.getErrorStatus() != PDU.noError) {
                throw new IOException(
                        "SNMP error: " + result.getErrorStatusText()
                );
            }

            return result.get(0).getVariable().toString();
        }
    }
}
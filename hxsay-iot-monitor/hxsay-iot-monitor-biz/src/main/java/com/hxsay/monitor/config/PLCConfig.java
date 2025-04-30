package com.hxsay.monitor.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@ConfigurationProperties(prefix = "plc")
public class PLCConfig {
    /**
     * PLC连接信息的配置
     */
    private List<PLCInfo> connections;

    public List<PLCInfo> getConnections() {
        return connections;
    }
    public void setConnections(List<PLCInfo> connections) {
        this.connections = connections;
    }
    public static class PLCInfo {
        private String ipAddress;
        private int rack;
        private int slot;

        public String getIpAddress() {
            return ipAddress;
        }

        public void setIpAddress(String ipAddress) {
            this.ipAddress = ipAddress;
        }

        public int getRack() {
            return rack;
        }

        public void setRack(int rack) {
            this.rack = rack;
        }

        public int getSlot() {
            return slot;
        }

        public void setSlot(int slot) {
            this.slot = slot;
        }
    }
}

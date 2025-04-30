package com.hxsay.monitor.config;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "spring.mqtt")
public class MqttConfigProperties {
    private String username;
    private String password;
    private String url;
    private Client client;
    private String[] inboundTopics;

    public static class Client {
        private String id;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }
    }

    public String[] getInboundTopics() {
        return inboundTopics;
    }

    public void setInboundTopics(String[] inboundTopics) {
        this.inboundTopics = inboundTopics;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getUrl() {
        return url;
    }

    public void setUrl(String url) {
        this.url = url;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

}    
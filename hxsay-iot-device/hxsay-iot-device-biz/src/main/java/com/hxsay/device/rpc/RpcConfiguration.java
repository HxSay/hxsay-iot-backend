package com.hxsay.device.rpc;

import api.system.SystemServiceApi;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.context.annotation.Configuration;

@Configuration(proxyBeanMethods = false)
@EnableFeignClients(clients = {SystemServiceApi.class})
public class RpcConfiguration {
}

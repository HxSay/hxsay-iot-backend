package com.hxsay.monitor;

import lombok.Data;

import java.util.HashSet;
import java.util.Set;

@Data
public class IPConverter {

    public static String ROPEWAY_IOT_MSG = "ropeway_iot_msg";

    //todo 可以采用redis、配置在ymal等方式优化
    public static Set<String> ropewayIP = new HashSet<>(Set.of("192.168.1.10","192.168.1.11"));

    public static String ipToTopic(String ipAddress){
        if(ropewayIP.contains(ipAddress)){
            return ROPEWAY_IOT_MSG;
        //todo 添加其它硬件ip地址配置
        }else{
            return null;
        }
    }
}

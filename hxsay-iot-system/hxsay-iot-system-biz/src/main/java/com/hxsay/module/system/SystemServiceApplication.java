package com.hxsay.module.system;


import hxsay.iot.common.minio.service.HxMinioUtils;
import hxsay.iot.common.utils.HxFileUtils;
import io.minio.MinioClient;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.client.RestTemplate;

@EnableFeignClients
@EnableDiscoveryClient
@SpringBootApplication()
@ComponentScan(basePackages = {"hxsay.iot.common"})
public class SystemServiceApplication {

    public static void main(String[] args){
        SpringApplication.run(SystemServiceApplication.class,args);
    }


}

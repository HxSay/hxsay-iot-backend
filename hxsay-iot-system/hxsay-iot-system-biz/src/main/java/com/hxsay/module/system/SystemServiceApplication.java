package com.hxsay.module.system;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication()
@MapperScan("com.hxsay.module.system")
public class SystemServiceApplication {

    public static void main(String[] args){
        SpringApplication.run(SystemServiceApplication.class,args);
    }

}

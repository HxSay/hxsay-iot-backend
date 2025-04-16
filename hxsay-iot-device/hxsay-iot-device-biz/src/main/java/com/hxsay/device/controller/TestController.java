package com.hxsay.device.controller;

import api.system.SystemServiceApi;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/device-test")
public class TestController {
    @Resource
    @Lazy
    SystemServiceApi systemServiceApi;

    @GetMapping("/test")
    public String test() {
        return systemServiceApi.feignTest();
    }
}

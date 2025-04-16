package com.hxsay.module.system.api;

import api.system.SystemServiceApi;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SystemServiceApiImpl implements SystemServiceApi {
    @Override
    public String feignTest() {
        return "feignTest";
    }
}

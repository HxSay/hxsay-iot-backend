package com.hxsay.module.system.handler;

import cn.dev33.satoken.util.SaResult;
import hxsay.iot.common.domain.entity.CommonResult;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {
    // 全局异常拦截 
    @ExceptionHandler
    public CommonResult<String> handlerException(Exception e) {
        e.printStackTrace(); 
        return CommonResult.error(500, e.getMessage());
    }
}
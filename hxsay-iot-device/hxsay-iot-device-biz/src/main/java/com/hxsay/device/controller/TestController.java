package com.hxsay.device.controller;

import api.system.SystemServiceApi;
import hxsay.iot.common.minio.service.HxMinioUtils;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Lazy;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.multipart.support.ByteArrayMultipartFileEditor;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;

@RestController
@RequestMapping("/device-test")
public class TestController {
    @Resource
    @Lazy
    SystemServiceApi systemServiceApi;
    @Resource
    @Lazy
    HxMinioUtils hxMinioUtils;

    @GetMapping("/test")
    public String test() {
        return systemServiceApi.feignTest();
    }

    @GetMapping("/minioUpload")
    public String minioUpload() throws IOException, NoSuchAlgorithmException, InvalidKeyException {
        MultipartFile multipartFile = new MockMultipartFile(
                "file", // 文件名
                "test.txt", // 原始文件名
                "text/plain", // 文件类型
                "hello world! this is minio test".getBytes() // 文件内容的字节数组
        );
        hxMinioUtils.uploadFile("test", "test.txt", multipartFile);
        return "success!";
    }
}

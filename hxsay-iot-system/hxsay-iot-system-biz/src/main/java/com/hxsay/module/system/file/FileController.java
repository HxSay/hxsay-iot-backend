package com.hxsay.module.system.file;

import hxsay.iot.common.domain.entity.CommonResult;
import hxsay.iot.common.utils.HxFileUtils;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.tags.Tags;
import jakarta.annotation.Resource;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Lazy;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@Tag(name = "FileController", description = "文件上传")
@RestController("/file")
public class FileController {
    @Resource
    HxFileUtils hxFileUtils;

    /**
     * 上传图片
     * @param file
     * @return
     */
     @PostMapping("/uploadImage")
     public CommonResult<String> uploadImage(MultipartFile file)  {
         String url = hxFileUtils.uploadImageWithURL(file);
         return CommonResult.success(url);
     }
}

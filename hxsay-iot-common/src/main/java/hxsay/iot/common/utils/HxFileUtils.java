package hxsay.iot.common.utils;

import hxsay.iot.common.exception.enums.ErrorCodeConstants;
import hxsay.iot.common.exception.util.ServiceExceptionUtil;
import hxsay.iot.common.minio.service.HxMinioUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

@Component
public class HxFileUtils {
    @Autowired
    HxMinioUtils minioUtils;
    public static final String IMAGE_BUCKET_NAME = "image";

    /**
     * 上传图片到minio文件系统,并返回url
     */
    public String uploadImageWithURL(MultipartFile file) {
        String fileName = UUID.randomUUID().toString();
        try {
            return minioUtils.uploadFileWithURL(IMAGE_BUCKET_NAME, fileName, file);
        }catch (Exception e){
            throw ServiceExceptionUtil.exception(ErrorCodeConstants.MINIO_UPLOAD_ERROR,e.getMessage());
        }
    }
}

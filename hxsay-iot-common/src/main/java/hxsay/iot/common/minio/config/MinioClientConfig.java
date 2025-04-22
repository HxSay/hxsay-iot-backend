package hxsay.iot.common.minio.config;

import io.minio.MinioClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class MinioClientConfig {

    @Autowired
    private MinioConfigProperties minioConfigProperties;

    @Bean
    public MinioClient minioClient() {
        return MinioClient.builder()
               .endpoint(minioConfigProperties.getEndpoint())
               .credentials(minioConfigProperties.getAccessKey(), minioConfigProperties.getSecretKey())
               .build();
    }
}
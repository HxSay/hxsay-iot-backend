package hxsay.iot.common.utils;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class UtilsConfig {
    @Bean
    public HxStringUtils hxStringUtils() {
        return new HxStringUtils();
    }
}

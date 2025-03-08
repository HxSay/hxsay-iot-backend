package com.hxsay.module.system.oth;

import com.baomidou.mybatisplus.extension.ddl.IDdl;
import com.baomidou.mybatisplus.extension.ddl.SimpleDdl;
import org.springframework.boot.autoconfigure.condition.ConditionalOnMissingBean;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

@Component
public class  BeanInspection {
    @Bean
    @ConditionalOnMissingBean
    public IDdl simpleDdl() {
        return new SimpleDdl();
    }
}

package com.ldxy.config;

import com.ldxy.exception.FileUplodExcepion;
import com.ldxy.util.FileUploadValidator;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
@Slf4j
@Configuration
public class FileUploadConfig {
    @Bean
    public FileUploadValidator fileUploadValidator(FileUploadProperties properties) {
        // 在创建时可以对配置做额外校验或处理
        log.info("文件上传配置加载完成");
        log.info("允许类型: " + properties.getAllowedTypes());
        log.info("最大文件大小: " + properties.getMaxFileSize() + "MB");
        // 可以在这里做启动时校验
        if (properties.getAllowedTypes() == null || properties.getAllowedTypes().isEmpty()) {
            throw new FileUplodExcepion("文件上传类型不能为空");
        }
        return new FileUploadValidator(properties);
    }
}

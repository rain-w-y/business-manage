package com.ldxy.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Data
@ConfigurationProperties(prefix = "file.upload")
public class FileUploadProperties {
    private List<String> allowedTypes;
    private int maxFileSize = 10;
    private int maxTotalSize = 50;
    private String savePath = "./uploads/";
}

package com.ldxy.util;
import com.ldxy.config.FileUploadProperties;
import com.ldxy.exception.FileUplodExcepion;
import lombok.extern.slf4j.Slf4j;
@Slf4j
public class FileUploadValidator {
    private final FileUploadProperties properties;
    public FileUploadValidator(FileUploadProperties properties) {//注入FileUploadProperties对象
        this.properties = properties;
    }
    public void validate(String fileName, long fileSize) {
        // 校验文件类型
        String extension = fileName.substring(fileName.lastIndexOf("."));
        if (!properties.getAllowedTypes().contains(extension)) {
            log.info("不支持的文件类型");
            throw new FileUplodExcepion("不支持的文件类型");
        }
        // 校验文件大小
        long fileSizeMB = fileSize / (1024 * 1024);
        if (fileSizeMB > properties.getMaxFileSize()) {
            log.info("文件过大");
            throw new FileUplodExcepion("文件过大");
        }
    }
}

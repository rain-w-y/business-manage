package com.ldxy.controller;

import com.ldxy.config.FileUploadProperties;
import com.ldxy.util.FileUploadValidator;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
@RestController
@RequestMapping("/file")
public class FileUploadController {
    @Autowired
    private FileUploadProperties uploadProps;  // 直接注入配置
    @Autowired
    private FileUploadValidator validator;     // 注入校验器
    @PostMapping("/upload")
    public String upload(@RequestParam("file") MultipartFile file) {
        // 1.使用校验器校验
        validator.validate(file.getOriginalFilename(), file.getSize());
        // 2.保存文件
        try {
            File saveDir = new File(uploadProps.getSavePath());
            if (!saveDir.exists()) {
                saveDir.mkdirs();
            }
            File destFile = new File(uploadProps.getSavePath() +"/"+ file.getOriginalFilename());
            file.transferTo(destFile);
            return "上传成功";
        } catch (Exception e) {
            return "上传失败";
        }
    }
}

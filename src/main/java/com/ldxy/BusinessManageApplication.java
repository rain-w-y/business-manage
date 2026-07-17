package com.ldxy;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class BusinessManageApplication {

    public static void main(String[] args) {
        SpringApplication.run(BusinessManageApplication.class, args);
    }

}

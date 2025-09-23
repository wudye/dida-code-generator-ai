package com.mwu;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class BackendMonolithicVersionApplication {

    public static void main(String[] args) {
        SpringApplication.run(BackendMonolithicVersionApplication.class, args);
    }

}



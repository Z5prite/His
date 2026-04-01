package com.neutech.his;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.neutech.his.mapper")
public class HisSystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(HisSystemApplication.class, args);
    }
}
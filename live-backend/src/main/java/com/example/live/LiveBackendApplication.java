package com.example.live;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.example.live.mapper")
public class LiveBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(LiveBackendApplication.class, args);
    }

}

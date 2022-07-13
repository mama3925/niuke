package com.muzi.community;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.muzi.community.dao")
public class NiukeApplication {

    public static void main(String[] args) {
        SpringApplication.run(NiukeApplication.class, args);
    }

}

package com.fk.reim;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@MapperScan("com.fk.reim.mapper")
public class FkReimServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(FkReimServiceApplication.class, args);
    }
}
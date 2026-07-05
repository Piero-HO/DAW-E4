package com.helpdesk.msasignaciones;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@EnableFeignClients
@SpringBootApplication
public class MsAsignacionesApplication {
    public static void main(String[] args) {
        SpringApplication.run(MsAsignacionesApplication.class, args);
    }
}
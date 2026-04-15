package com.example.useraysnchronousservicedemo;

import org.springframework.boot.SpringApplication;

public class TestUserAysnchronousServiceDemoApplication {

    public static void main(String[] args) {
        SpringApplication.from(UserAysnchronousServiceDemoApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}

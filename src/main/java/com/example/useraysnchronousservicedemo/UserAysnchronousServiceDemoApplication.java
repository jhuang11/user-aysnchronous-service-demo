package com.example.useraysnchronousservicedemo;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;
import org.springframework.scheduling.annotation.EnableAsync;

@OpenAPIDefinition(
        info = @Info(
                title = "User API",
                version = "1.0",
                description = "API documentation for managing users"
        )
)

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
@EnableAsync
public class UserAysnchronousServiceDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(UserAysnchronousServiceDemoApplication.class, args);
    }

}

package com.fitpro.userservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class UserserviceApplication {

    public static void main(String[] args) {
        System.out.println(System.getenv("USER_DB_URI"));
        System.out.println(System.getenv());
        SpringApplication.run(UserserviceApplication.class, args);
    }

}

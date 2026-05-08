package com.mark;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EnginerringCutOff {

    public static void main(String[] args) {

        // Change server port to 9090
        System.setProperty("server.port", "9090");

        SpringApplication.run(EnginerringCutOff.class, args);
    }
}
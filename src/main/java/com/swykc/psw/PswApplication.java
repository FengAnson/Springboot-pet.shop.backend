package com.swykc.psw;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@RequiredArgsConstructor
@EnableAsync
public class PswApplication {

    public static void main(String[] args) {
        SpringApplication.run(PswApplication.class, args);
    }

}

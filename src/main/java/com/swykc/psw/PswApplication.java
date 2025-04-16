package com.swykc.psw;

import lombok.RequiredArgsConstructor;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.data.redis.RedisRepositoriesAutoConfiguration;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication(exclude = { RedisRepositoriesAutoConfiguration.class })
@RequiredArgsConstructor
@EnableAsync
public class PswApplication {

    public static void main(String[] args) {
        SpringApplication.run(PswApplication.class, args);
    }

}

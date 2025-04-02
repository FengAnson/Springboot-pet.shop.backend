package com.swykc.psw;

import com.swykc.psw.Initializer.DataInitializer;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
@RequiredArgsConstructor
public class PswApplication implements CommandLineRunner {

    private final DataInitializer dataInitializer;

    public static void main(String[] args) {
        SpringApplication.run(PswApplication.class, args);
    }

    @Override
    public void run(String... args) {
        dataInitializer.initialize();
    }
}

package de.morjahome.weddingwebsite;

import org.springframework.boot.SpringApplication;

public class TestWeddingwebsiteApplication {

    public static void main(String[] args) {
        SpringApplication.from(WeddingwebsiteApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}

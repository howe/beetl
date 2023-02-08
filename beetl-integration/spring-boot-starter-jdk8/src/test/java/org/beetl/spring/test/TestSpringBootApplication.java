package org.beetl.spring.test;

import org.beetl.ext.spring.BeetlEnable;

import org.springframework.boot.SpringApplication;


@org.springframework.boot.autoconfigure.SpringBootApplication
@BeetlEnable
public class TestSpringBootApplication {
    public static void main(String[] args) {
        SpringApplication.run(TestSpringBootApplication.class, args);
    }

}

package org.beetl.spring.test;

import org.beetl.ext.spring6.BeetlEnable;
import org.springframework.boot.SpringApplication;

@org.springframework.boot.autoconfigure.SpringBootApplication
@BeetlEnable
public class SpringBootApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpringBootApplication.class, args);
    }

}

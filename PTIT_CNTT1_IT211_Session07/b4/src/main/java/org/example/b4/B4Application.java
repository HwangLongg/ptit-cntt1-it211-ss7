package org.example.b4;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class B4Application {
    public static void main(String[] args) {
        SpringApplication.run(B4Application.class, args);
    }

}

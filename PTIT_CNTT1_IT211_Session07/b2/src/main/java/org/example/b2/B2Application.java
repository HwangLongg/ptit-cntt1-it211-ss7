package org.example.b2;

import org.example.b2.service.ProductService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class B2Application {

    public static void main(String[] args) {
        SpringApplication.run(B2Application.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(ProductService productService) {
        return args -> {
            productService.add("Laptop");
        };
    }

}

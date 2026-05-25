package org.example.b1;

import org.example.b1.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
@EnableAspectJAutoProxy
@SpringBootApplication
public class B1Application {

    public static void main(String[] args) {
        SpringApplication.run(B1Application.class, args);
    }
    @Bean
    public CommandLineRunner commandLineRunner(TransactionService service) {
        return args -> {
            service.processPayment("123456",200000);
        };
    }
}

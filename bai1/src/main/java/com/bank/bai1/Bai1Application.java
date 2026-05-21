package com.bank.bai1;

import com.bank.bai1.service.TransactionService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class Bai1Application {

    public static void main(String[] args) {
        SpringApplication.run(Bai1Application.class, args);
    }
    @Bean
    public CommandLineRunner runner(TransactionService service){
        return args -> {
            service.processPayment("12345",20000);
            System.out.println("SERVICE: Đang xử lý thanh toán cho tài khoản 12345");
        };
    }
}

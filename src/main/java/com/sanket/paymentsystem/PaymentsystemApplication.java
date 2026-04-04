package com.sanket.paymentsystem;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@EnableJpaAuditing
@SpringBootApplication
public class PaymentsystemApplication {

    public static void main(String[] args) {
        SpringApplication.run(PaymentsystemApplication.class, args);
    }
}

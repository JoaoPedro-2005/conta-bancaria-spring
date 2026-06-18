package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.example.demo.model.ContaBancaria;
import com.example.demo.repository.ContaBancariaRepository;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @Bean
    CommandLineRunner initData(ContaBancariaRepository repo) {
        return args -> {
            ContaBancaria c1 = new ContaBancaria("001", "Joao", true);
            c1.depositar(500.0);

            ContaBancaria c2 = new ContaBancaria("002", "Maria", true);
            c2.depositar(1000.0);

            ContaBancaria c3 = new ContaBancaria("003", "Pedro", false);

            repo.save(c1);
            repo.save(c2);
            repo.save(c3);

            System.out.println("Contas cadastradas para teste");
        };
    }
}

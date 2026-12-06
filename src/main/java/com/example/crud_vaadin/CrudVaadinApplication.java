package com.example.crud_vaadin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudVaadinApplication {

    @org.springframework.context.annotation.Bean
    public org.springframework.boot.CommandLineRunner loadData(CustomerRepository repository) {
        return args -> {
            repository.save(new Customer("Jack", "Bauer", "jack.bauer@example.com"));
            repository.save(new Customer("Chloe", "O'Brian", "chloe.obrian@example.com"));
            repository.save(new Customer("Kim", "Bauer", "kim.bauer@example.com"));
            repository.save(new Customer("David", "Palmer", "david.palmer@example.com"));
            repository.save(new Customer("Michelle", "Dessler", "michelle.dessler@example.com"));


        };
    }

    public static void main(String[] args) {
        SpringApplication.run(CrudVaadinApplication.class, args);
    }
}
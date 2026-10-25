package com.example.crud_vaadin;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class CrudVaadinApplication {

    @org.springframework.context.annotation.Bean
    public org.springframework.boot.CommandLineRunner loadData(CustomerRepository repository) {
        return args -> {
            repository.save(new Customer("Jack", "Bauer"));
            repository.save(new Customer("Chloe", "O'Brian"));
            repository.save(new Customer("Kim", "Bauer"));
            repository.save(new Customer("David", "Palmer"));
            repository.save(new Customer("Michelle", "Dessler"));
        };
    }

    public static void main(String[] args) {
        SpringApplication.run(CrudVaadinApplication.class, args);
    }
}
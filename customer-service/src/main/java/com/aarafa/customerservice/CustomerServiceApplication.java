package com.aarafa.customerservice;

import com.aarafa.customerservice.entites.Customer;
import com.aarafa.customerservice.service.CustomerService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class CustomerServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner commandLineRunner(CustomerService customerService) {
        return args -> {
              List<String> names = List.of("Nicolas", "Peter", "Lina");
              names.forEach(name->
                      customerService.saveCustomer(Customer.builder()
                              .name(name)
                              .email(name + "@yopmail.com").build()));
        };
    }
}

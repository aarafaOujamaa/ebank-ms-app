package com.aarafa.customerservice.controllers;

import com.aarafa.customerservice.entites.Customer;
import com.aarafa.customerservice.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class CustomerRestController {


     private CustomerService customerService;

     public CustomerRestController(CustomerService customerService) {
         this.customerService = customerService;
     }


     @GetMapping("/customers")
    public List<Customer> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/customers/{id}")
    public Customer findCustomerById(@PathVariable Long id) {
        return customerService.findCustomerById(id);
    }

    @PostMapping("/customers/saveCustomer")
    public Customer saveCustomer(@RequestBody Customer customer) {
        return customerService.saveCustomer(customer);
    }
}

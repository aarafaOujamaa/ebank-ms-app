package com.aarafa.customerservice.service;


import com.aarafa.customerservice.entites.Customer;
import com.aarafa.customerservice.repository.CustomerRepository;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;

import javax.swing.text.html.Option;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository  customerRepository) {
        this.customerRepository = customerRepository;
    }

   @McpTool(description = "Get All customers")
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }

    @McpTool(description = "Find a customer by id")
    public Customer findCustomerById(@McpToolParam(description = "The customer id") Long id) {
        return customerRepository.findById(id).orElseThrow(
                () -> new RuntimeException("Customer Not Found")
        );
    }

    @McpTool(description = "Save a new Customer")
    public Customer saveCustomer(@McpToolParam(description = "The Customer to save (name, email)") Customer customer) {
        //Customer customer1 = customerRepository.findCustomerByEmail(customer.getEmail());
        return customerRepository.save(customer);
    }
}

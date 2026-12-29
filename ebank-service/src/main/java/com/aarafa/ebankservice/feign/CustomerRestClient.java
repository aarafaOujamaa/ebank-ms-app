package com.aarafa.ebankservice.feign;


import com.aarafa.ebankservice.model.Customer;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

// FeignClient : Permet de creer un client rest d'une facon déclarative(via des sinterfaces)
@FeignClient(name = "customer-service") // le nom service , pour chercher l'adresse via Discovery Service
public interface CustomerRestClient {

    @GetMapping("/customers/{id}")
    @CircuitBreaker(name="customerService" , fallbackMethod = "getDefaultCustomer")
    Customer getCustomerById(@PathVariable Long id);


    default Customer getDefaultCustomer(Long id, Exception e) {
        return new Customer(id, "Not avaible service", "Not avaible service");
    }


}

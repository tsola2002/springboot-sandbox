package com.tsola2002.h2crud.controller;

import com.tsola2002.h2crud.entity.Customer;
import com.tsola2002.h2crud.service.CustomerService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    //READ ALL CUSTOMERS ENDPOINT
    @GetMapping
    public List<Customer> getAllCustomers(){
        return customerService.getAllCustomers();
    }


}

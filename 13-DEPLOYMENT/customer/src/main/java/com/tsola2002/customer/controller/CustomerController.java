package com.tsola2002.customer.controller;

import com.tsola2002.customer.entity.Customer;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/v1/customer")
public class CustomerController {

    @GetMapping
    public List<Customer> getAllCustomers() {

        return Arrays.asList(
                new Customer(1,"John Doe", "Lekki", "Male"),
                new Customer(2,"Reynard Wilson", "Ajah", "Male"),
                new Customer(3,"Pearl Wilson", "Ikeja", "Female"),
                new Customer(4,"Peculiar Jackson", "Ikoyi", "Female")
                );

    }


}

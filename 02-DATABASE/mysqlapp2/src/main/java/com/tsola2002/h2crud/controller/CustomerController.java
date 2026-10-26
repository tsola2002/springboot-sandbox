package com.tsola2002.h2crud.controller;

import com.tsola2002.h2crud.entity.Customer;
import com.tsola2002.h2crud.service.CustomerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
public class CustomerController {

    // THIS CREATES THE CUSTOMER SERVICE OBJECT
    private final CustomerService customerService;

    public CustomerController(CustomerService customerService) {
        this.customerService = customerService;
    }

    // GET: Retrieve all customers
    @GetMapping
    public List<Customer> getAllCustomers(){

        return customerService.getAllCustomers();
    }

    // GET: Retrieve a customer by ID
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getCustomerById(@PathVariable Integer id){
       Customer customer = customerService.getCustomerById(id);
       return ResponseEntity.ok(customer);
    }

    // POST: Create a new customer
//    @PostMapping
//    public ResponseEntity<Customer> createCustomer(
//            @RequestBody Customer customer){
//        Customer savedCustomer = customerService.createCustomer(customer);
//        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
//    }

    // POST: Create a new customer
    @PostMapping
    public ResponseEntity<List<Customer>> createCustomer(
            @RequestBody List<Customer> customer){
        List<Customer> savedCustomer = new java.util.ArrayList<>(List.of());
        for (int i=0; i < customer.size(); i++) {
            Customer newCustomer = customerService.createCustomer(customer.get(i));
            savedCustomer.add(newCustomer);
        }
        return new ResponseEntity<>(savedCustomer, HttpStatus.CREATED);
    }

    // PUT: Update an existing customer
    @PutMapping("/{id}")
    public ResponseEntity<Customer> updateCustomer(
            @PathVariable Integer id,
            @RequestBody Customer customer){
        Customer updatedCustomer = customerService.
                updateCustomer(id, customer);
        return ResponseEntity.ok(updatedCustomer);
    }

    // DELETE: Delete a customer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCustomer(@PathVariable Integer id){
        customerService.deleteCustomer(id);
        return ResponseEntity.noContent().build();
    }
}

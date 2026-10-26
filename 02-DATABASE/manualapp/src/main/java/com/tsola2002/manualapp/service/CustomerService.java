package com.tsola2002.manualapp.service;

import com.tsola2002.manualapp.entity.Customer;
import com.tsola2002.manualapp.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CustomerService {

    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    public List<Customer> getAllCustomers(){
        return customerRepository.findAll();
    }

    public Customer getCustomerById(Integer id){
        return customerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Customer Not Found"));
    }

    public Customer createCustomer(Customer customer){
        return customerRepository.save(customer);
    }

    public Customer updateCustomer(Integer id, Customer updatedCustomer){
        Customer existingCustomer = getCustomerById(id);

        existingCustomer.setName(updatedCustomer.getName());
        existingCustomer.setAddress(updatedCustomer.getAddress());
        existingCustomer.setGender(updatedCustomer.getGender());

        return customerRepository.save(existingCustomer);
    }

    public void deleteCustomer(Integer id){
        customerRepository.deleteById(id);
    }

}

package com.tsola2002.customerservice.controller;

import com.tsola2002.customerservice.dto.CustomerRegistrationRequest;
import com.tsola2002.customerservice.dto.FraudResponse;
import com.tsola2002.customerservice.service.CustomerService;
import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;



@RestController
@RequestMapping("/api/customers")
@Slf4j
public class CustomerController {

    private final RestTemplate restTemplate;

    public CustomerController(RestTemplate restTemplate, CustomerService customerService) {
        this.restTemplate = restTemplate;
        this.customerService = customerService;
    }

    private final CustomerService customerService;

    @PostMapping
    public void registerCustomer(@RequestBody CustomerRegistrationRequest customerRegistrationRequest) {
        log.info("new customer registration {}", customerRegistrationRequest);

        customerService.registerCustomer(customerRegistrationRequest);
    }

    @GetMapping("/{customerId}")
    public String checkCustomer(@PathVariable("customerId") String customerId) {

        log.info("Customer request received to be sent to fraud service: {}", customerId);

        String url = "http://localhost:8081/api/fraud/" + customerId;

        FraudResponse response = restTemplate.getForObject(url, FraudResponse.class);

        log.info("Fraud service response received: {}", response);

        return response.isFraudulent()
                ? "Customer is FRAUDULENT"
                : "Customer is CLEAN";
    }
}

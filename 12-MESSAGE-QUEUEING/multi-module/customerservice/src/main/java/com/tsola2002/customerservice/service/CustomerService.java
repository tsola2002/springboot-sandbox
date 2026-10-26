
package com.tsola2002.customerservice.service;

import com.tsola2002.amqp.producer.RabbitMQMessageProducer;
import com.tsola2002.clients.fraud.FraudCheckResponse;
import com.tsola2002.clients.fraud.FraudClient;
import com.tsola2002.clients.notification.NotificationRequest;
import com.tsola2002.customerservice.dto.CustomerRegistrationRequest;
import com.tsola2002.customerservice.entity.Customer;
import com.tsola2002.customerservice.repository.CustomerRepository;

import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final FraudClient fraudClient;
    private final RabbitMQMessageProducer rabbitMQMessageProducer;

    // Explicit constructor for dependency injection
    public CustomerService(
            CustomerRepository customerRepository,
            FraudClient fraudClient,
            RabbitMQMessageProducer rabbitMQMessageProducer) {

        this.customerRepository = customerRepository;
        this.fraudClient = fraudClient;
        this.rabbitMQMessageProducer = rabbitMQMessageProducer;
    }

    public void registerCustomer(CustomerRegistrationRequest request) {

        Customer customer = Customer.builder()
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .build();

        // TODO: Check if email is valid
        // TODO: Check if email is not already taken
        customerRepository.saveAndFlush(customer);

        // Check whether the customer is a fraudster
        FraudCheckResponse fraudCheckResponse =
        fraudClient.isFraudster(customer.getId());

        if (Boolean.TRUE.equals(fraudCheckResponse.fraudulent())) {
        throw new IllegalStateException("fraudster");
        }

        // Prepare the notification message
        NotificationRequest notificationRequest =
                new NotificationRequest(
                        customer.getId(),
                        customer.getEmail(),
                        String.format(
                                "Hi %s, message from rabbitmq",
                                customer.getFirstName()
                        )
                );

        // Publish the message to RabbitMQ
        rabbitMQMessageProducer.publish(
                notificationRequest,
                "internal.exchange",
                "internal.notification.routing-key"
        );
    }
}

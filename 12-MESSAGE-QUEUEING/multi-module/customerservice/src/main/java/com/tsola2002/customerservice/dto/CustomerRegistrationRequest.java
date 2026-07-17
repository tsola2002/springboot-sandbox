package com.tsola2002.customerservice.dto;

public record CustomerRegistrationRequest(
        String firstName,
        String lastName,
        String email) {
}

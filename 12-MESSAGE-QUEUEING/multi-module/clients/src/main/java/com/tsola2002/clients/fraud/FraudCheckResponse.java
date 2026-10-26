package com.tsola2002.clients.fraud;
public record FraudCheckResponse(
    String customerId,
    Boolean fraudulent
) {
}


package com.tsola2002.clients.fraud;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.tsola2002.clients.fraud.FraudCheckResponse;

@FeignClient(
    name = "fraud",
    url = "${clients.fraud.url}"
)
public interface FraudClient {

    @GetMapping("/api/fraud/{customerId}")
    FraudCheckResponse isFraudster(
    @PathVariable("customerId") Integer customerId
);
}

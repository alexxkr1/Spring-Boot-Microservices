package org.example;

import lombok.AllArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/frauds")
@AllArgsConstructor
@Slf4j
public class FraudController {
    private final FraudService fraudService;

    @GetMapping("/{customerId}")
    public FraudCheckResponse checkFraud(@PathVariable("customerId") Integer customerId){
        boolean isFraudulentCustomer = fraudService.isFraudulentCustomer(customerId);
        log.info("Fraud check request for customer {}", customerId);
        return new FraudCheckResponse(isFraudulentCustomer);
    }
}

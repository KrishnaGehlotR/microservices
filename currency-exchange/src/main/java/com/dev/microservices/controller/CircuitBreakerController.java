package com.dev.microservices.controller;

import io.github.resilience4j.bulkhead.annotation.Bulkhead;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class CircuitBreakerController {

    private static Logger logger = LoggerFactory.getLogger(CircuitBreakerController.class);

    @Autowired
    RestTemplate restTemplate;

    @GetMapping("/sample-api-rtry")
    @Retry(name = "sample-api-rtry", fallbackMethod = "fallbackMethodRetryResponse")
    public String sampleApiRetry(){
        logger.info("Sample API call received for Retry");
        ResponseEntity<String> forEntity = restTemplate.getForEntity("http://localhost:8080/retry-endpoint", String.class);
        return forEntity.getBody();
    }

    @GetMapping("/sample-api-cb")
    @CircuitBreaker(name = "sample-api-cb", fallbackMethod = "fallbackMethodCircuitBreakerResponse")
    public String sampleApiCircuitBreaker(){
        logger.info("Sample API call received for Circuit Breaker");
        ResponseEntity<String> forEntity = restTemplate.getForEntity("http://localhost:8080/circuit-breaker-endpoint", String.class);
        return forEntity.getBody();
    }

    @GetMapping("/sample-api-rl")
    @RateLimiter(name = "sample-api-rl")
    public String sampleApiRateLimiter(){
        logger.info("Sample API call received for Rate Limiter");
        ResponseEntity<String> forEntity = restTemplate.getForEntity("http://localhost:8080/rate-limiter-endpoint", String.class);
        return forEntity.getBody();
    }

    @GetMapping("/sample-api-bh")
    @Bulkhead(name = "sample-api-bh")
    public String sampleApiBulkhead(){
        logger.info("Sample API call received for Bulkhead");
        ResponseEntity<String> forEntity = restTemplate.getForEntity("http://localhost:8080/bulkhead-endpoint", String.class);
        return forEntity.getBody();
    }

    private String fallbackMethodRetryResponse(Exception ex) {
        logger.error("Retry fallback method called due to: {}", ex.getMessage());
        return "Retry fallback response: Service is currently unavailable. Please try again later...😊";
    }

    private String fallbackMethodCircuitBreakerResponse(Exception ex) {
        logger.error("Circuit breaker fallback method called due to: {}", ex.getMessage());
        return "Circuit breaker fallback response: Service is currently unavailable. Please try again later...😊";
    }
}

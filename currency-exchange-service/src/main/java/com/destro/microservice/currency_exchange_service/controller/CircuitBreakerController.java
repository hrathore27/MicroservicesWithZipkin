package com.destro.microservice.currency_exchange_service.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.ratelimiter.RequestNotPermitted;
import io.github.resilience4j.ratelimiter.annotation.RateLimiter;
import io.github.resilience4j.retry.annotation.Retry;

@RestController
public class CircuitBreakerController {
	
	@Autowired
	private RestTemplate restTemplate;
	
	private Logger logger = LoggerFactory.getLogger(CircuitBreakerController.class);

	@GetMapping("/sample-api")
	@Retry(name = "sample-api", fallbackMethod = "sampleResponseMethod")
	@CircuitBreaker(name = "sample-api", fallbackMethod = "sampleResponseMethod")
	@RateLimiter(name = "sample-api", fallbackMethod = "sampleResponseMethodRateLimiter")
	public String sampleAPI() {
		logger.info("Sample API called");
		ResponseEntity<String> response = restTemplate.getForEntity(
			"http://localhost:8080/sample-api", String.class);
		
		return response.getBody();
	}
	
	public String sampleResponseMethod(Exception ex) {
		logger.info("Fallback method called");
		return "Service is currently unavailable. Please try again later.";
	}
	
	public String sampleResponseMethodRateLimiter(RequestNotPermitted ex) {
		logger.info("sampleResponseMethodRateLimiter method called");
		return "Limit End. Please try again later.";
	}

}

package com.destro.microservice.currency_conversion_service.controller;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import com.destro.microservice.currency_conversion_service.bean.CurrencyConversion;
import com.destro.microservice.currency_conversion_service.feign.CurrencyExchangeFeignClient;

@RestController
@RequestMapping("/currency-conversion")
public class CurrencyConversionController {
	
	private Logger logger = LoggerFactory.getLogger(CurrencyConversionController.class);

	@Autowired
	private RestTemplate restTemplate;
	
	@Autowired
	private CurrencyExchangeFeignClient currencyExchangeFeignClient;

	@GetMapping("/{from}/{to}/{quantity}")
	public ResponseEntity<CurrencyConversion> getConversion(@PathVariable String from, @PathVariable String to,
			@PathVariable BigDecimal quantity) {

		logger.info("getConversion called with {} to {} quantity {}", from, to, quantity);
		Map<String, String> uriVariable = new HashMap<>();
		uriVariable.put("from", from);
		uriVariable.put("to", to);

		ResponseEntity<CurrencyConversion> responseEntity = restTemplate
				.getForEntity("http://localhost:8000/currency-exchange/{from}/{to}", CurrencyConversion.class, uriVariable);

		CurrencyConversion currencyConversion = new CurrencyConversion(responseEntity.getBody().getId(), from, to,
				quantity, quantity.multiply(responseEntity.getBody().getConversionMultiple()),
				responseEntity.getBody().getConversionMultiple(), responseEntity.getBody().getEnvironment() + " rest");

		return new ResponseEntity<CurrencyConversion>(currencyConversion, responseEntity.getStatusCode());
	}
	
	@GetMapping("/feign/{from}/{to}/{quantity}")
	public ResponseEntity<CurrencyConversion> getConversionByUsingFeign(@PathVariable String from, @PathVariable String to,
			@PathVariable BigDecimal quantity) {

		logger.info("getConversionByUsingFeign called with {} to {} quantity {}", from, to, quantity);
		ResponseEntity<CurrencyConversion> responseEntity = currencyExchangeFeignClient.getCurrencyExchange(from, to);

		CurrencyConversion currencyConversion = new CurrencyConversion(responseEntity.getBody().getId(), from, to,
				quantity, quantity.multiply(responseEntity.getBody().getConversionMultiple()),
				responseEntity.getBody().getConversionMultiple(), responseEntity.getBody().getEnvironment() + " feign");

		return new ResponseEntity<CurrencyConversion>(currencyConversion, responseEntity.getStatusCode());
	}

}

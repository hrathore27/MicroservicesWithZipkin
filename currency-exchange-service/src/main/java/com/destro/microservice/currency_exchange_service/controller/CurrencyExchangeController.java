package com.destro.microservice.currency_exchange_service.controller;

import java.util.Optional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.destro.microservice.currency_exchange_service.bean.CurrencyExchange;
import com.destro.microservice.currency_exchange_service.service.CurrencyExchangeService;

@RestController
@RequestMapping("/currency-exchange")
public class CurrencyExchangeController {
	
	private Logger logger = LoggerFactory.getLogger(CurrencyExchangeController.class);
	
	@Autowired
	private Environment environment;
	
	@Autowired
	private CurrencyExchangeService currencyExchangeService;

	@GetMapping("/{from}/{to}")
	public ResponseEntity<CurrencyExchange> getCurrencyExchange(@PathVariable String from, @PathVariable String to) {
		logger.info("getCurrencyExchange called with {} to {}", from, to);
		
		Optional<CurrencyExchange> currencyExchange = Optional.ofNullable(currencyExchangeService.findByFromAndTo(from, to));
		if(currencyExchange.isEmpty()) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
		currencyExchange.get().setEnvironment(environment.getProperty("local.server.port"));
		return new ResponseEntity<CurrencyExchange>(currencyExchange.get(), HttpStatus.OK);
	}
	
}

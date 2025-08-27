package com.destro.microservice.currency_exchange_service.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.destro.microservice.currency_exchange_service.bean.CurrencyExchange;
import com.destro.microservice.currency_exchange_service.repository.CurrrencyExchangeRepository;

@Service
public class CurrencyExchangeService {
	
	private final CurrrencyExchangeRepository currencyExchangeRepository;
	
	@Autowired
	public CurrencyExchangeService(CurrrencyExchangeRepository currencyExchangeRepository) {
		this.currencyExchangeRepository = currencyExchangeRepository;
	}
	
	public CurrencyExchange findByFromAndTo(String from, String to) {
		return currencyExchangeRepository.findByFromAndTo(from, to);
	}

}

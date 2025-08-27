package com.destro.microservice.currency_exchange_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.destro.microservice.currency_exchange_service.bean.CurrencyExchange;

public interface CurrrencyExchangeRepository extends JpaRepository<CurrencyExchange, Long> {

	public CurrencyExchange findByFromAndTo(String from, String to);

}
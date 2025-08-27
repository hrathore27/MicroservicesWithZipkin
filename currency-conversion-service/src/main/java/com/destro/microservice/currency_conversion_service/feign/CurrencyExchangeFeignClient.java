package com.destro.microservice.currency_conversion_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.destro.microservice.currency_conversion_service.bean.CurrencyConversion;

//@FeignClient(name = "currency-exchange", url = "http://localhost:8000", path = "/currency-exchange")
@FeignClient(name = "currency-exchange", path = "/currency-exchange")
public interface CurrencyExchangeFeignClient {

	@GetMapping("/{from}/{to}")
	public ResponseEntity<CurrencyConversion> getCurrencyExchange(@PathVariable String from, @PathVariable String to);

}

package com.dev.microservices.service;

import com.dev.microservices.entities.CurrencyExchange;

import java.util.Optional;

public interface CurrencyExchangeService {
    CurrencyExchange findByFromAndTo(String currencyFrom, String currencyTo);
}

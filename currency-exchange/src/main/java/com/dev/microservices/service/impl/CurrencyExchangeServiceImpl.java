package com.dev.microservices.service.impl;

import com.dev.microservices.entities.CurrencyExchange;
import com.dev.microservices.repository.CurrencyExchangeRepository;
import com.dev.microservices.service.CurrencyExchangeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CurrencyExchangeServiceImpl implements CurrencyExchangeService {

    @Autowired
    private CurrencyExchangeRepository currencyExchangeRepository;

    @Override
    public CurrencyExchange findByFromAndTo(String from, String to) {
        return currencyExchangeRepository.findByFromAndTo(from, to);
    }
}

package com.dev.microservices.Service.impl;

import com.dev.microservices.Service.CurrencyConversionService;
import com.dev.microservices.config.CurrencyExchangeProxy;
import com.dev.microservices.dto.CurrencyConversion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;
import java.util.HashMap;

@Service
public class CurrencyConversionServiceImpl implements CurrencyConversionService {

    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    CurrencyExchangeProxy currencyExchangeProxy;

    @Value("${CURRENCY_EXCHANGE_URL}")
    private String url;

    @Override
    public CurrencyConversion getCurrencyConversionRestTemplate(String from, String to, BigDecimal quantity) {
        HashMap<String, String> uriVariables = new HashMap<>();
        uriVariables.put("from", from);
        uriVariables.put("to", to);

        ResponseEntity<CurrencyConversion> response = restTemplate.getForEntity(url, CurrencyConversion.class, uriVariables);
        CurrencyConversion currencyConversion = response.getBody();
        return new CurrencyConversion(currencyConversion.getId(), from, to, quantity, currencyConversion.getConversionMultiple(), quantity.multiply(currencyConversion.getConversionMultiple()), currencyConversion.getEnvironment()+" "+"RestTemplate");
    }

    @Override
    public CurrencyConversion getCurrencyConversionFeign(String from, String to, BigDecimal quantity) {
        CurrencyConversion currencyConversion = currencyExchangeProxy.retrieveExchangeValue(from, to);
        return new CurrencyConversion(currencyConversion.getId(), from, to, quantity, currencyConversion.getConversionMultiple(), quantity.multiply(currencyConversion.getConversionMultiple()), currencyConversion.getEnvironment()+" "+"Feign");
    }
}

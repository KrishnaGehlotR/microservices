package com.dev.microservices.Service;

import com.dev.microservices.dto.CurrencyConversion;

import java.math.BigDecimal;

public interface CurrencyConversionService {

    CurrencyConversion getCurrencyConversionRestTemplate(String from, String to, BigDecimal quantity);
    CurrencyConversion getCurrencyConversionFeign(String from, String to, BigDecimal quantity);
}

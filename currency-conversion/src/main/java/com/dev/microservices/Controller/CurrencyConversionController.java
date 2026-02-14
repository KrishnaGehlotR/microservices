package com.dev.microservices.Controller;

import com.dev.microservices.Service.CurrencyConversionService;
import com.dev.microservices.config.CurrencyExchangeProxy;
import com.dev.microservices.dto.CurrencyConversion;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
@RequestMapping("/currency-conversion")
public class CurrencyConversionController {

    @Autowired
    CurrencyConversionService currencyConversionService;

    @GetMapping("resttemplate/from/{from}/to/{to}/quantity/{quantity}")
    public CurrencyConversion calculateCurrencyConversion(@PathVariable String from, @PathVariable String to, @PathVariable BigDecimal quantity) {
        return currencyConversionService.getCurrencyConversionRestTemplate(from, to, quantity);
    }

    @GetMapping("feign/from/{from}/to/{to}/quantity/{quantity}")
    public CurrencyConversion calculateCurrencyConversionFeign(@PathVariable String from, @PathVariable String to, @PathVariable BigDecimal quantity) {
        return currencyConversionService.getCurrencyConversionFeign(from, to, quantity);
    }
}
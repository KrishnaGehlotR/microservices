package com.dev.microservices.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.*;

import java.math.BigDecimal;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
@Entity
public class CurrencyExchange {

    @Id
    private Long id;
    @Column(name = "currencyFrom")
    private String from;
    @Column(name = "currencyTo")
    private String to;
    private BigDecimal conversionMultiple;
    private String environment;
}

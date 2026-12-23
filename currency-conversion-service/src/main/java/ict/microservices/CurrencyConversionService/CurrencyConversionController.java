/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.CurrencyConversionService;

import ict.bean.ExchangeRate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

/**
 *
 * @author himtinglee
 */
@RestController
public class CurrencyConversionController {
    @Autowired
    public RestTemplate rest;
    
    @GetMapping("/convert/{amount}/{from}/{to}")
    public double convertCurrency(@PathVariable double amount, @PathVariable String from, @PathVariable String to){
        ExchangeRate exchangeRate = rest.getForObject("http://exchangerate-service/exchange-rate/"+from+"/"+to, ExchangeRate.class);
        if (exchangeRate == null){
            return -1;
        }
        return exchangeRate.getRate()*amount;
    }
}

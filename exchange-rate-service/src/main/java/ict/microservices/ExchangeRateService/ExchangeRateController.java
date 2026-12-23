/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.ExchangeRateService;

import ict.bean.ExchangeRate;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


/**
 *
 * @author himtinglee
 */
@RestController
public class ExchangeRateController {
    
    @GetMapping("/exchange-rate/{from}/{to}")
    public ExchangeRate getExchangeRate(@PathVariable String from, @PathVariable String to){
        double rate = 1.0;
        if("USD".equalsIgnoreCase(from) && "EUR".equalsIgnoreCase(to)){
            rate = 0.85;
        }else if("EUR".equalsIgnoreCase(from) && "USD".equalsIgnoreCase(to)){
            rate = 1.18;
        }
        
        return new ExchangeRate(from, to, rate);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.bean;

/**
 *
 * @author himtinglee
 */
public class ExchangeRate {
    private String from;
    private String to;
    private double rate;
    
    public ExchangeRate(String from, String to, double rate){
        this.from = from;
        this.to = to;
        this.rate = rate;
    }
    
    public void setFrom(String from){
        this.from = from;
    }
    
    public void setTo(String to){
        this.to = to;
    }
    
    public void setRate(double rate){
        this.rate = rate;
    }
    
    public String getFrom(){
        return this.from;
    }
    
    public String getTo(){
        return this.to;
    }
    public double getRate(){
        return this.rate;
    }
}


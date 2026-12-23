/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.OrderProcessingService;

/**
 *
 * @author himtinglee
 */
public class Product {
    private Long id;
    private String name;
    private double price;
    
    public Product(Long id, String name, double price){
        this.id = id;
        this.name = name;
        this.price = price;
    }
    
    public void setId(Long id){
        this.id = id;
    }
    public void setName(String name){
        this.name = name;
    }
    public void setPrice(double price){
        this.price = price;
    }
    
    public Long getId(){
        return this.id;
    }
    
    public String getName(){
        return this.name;
    }
    public double getPrice(){
        return this.price;
    }
}

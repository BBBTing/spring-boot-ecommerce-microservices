/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.OrderProcessingService;

/**
 *
 * @author himtinglee
 */
public class Order {
    private Long id;
    private Long cartId;
    private Long productId;
    private int quantity;
    
    public Order(Long id, Long cartId, Long productId, int quantity){
        this.id = id;
        this.cartId = cartId;
        this.productId = productId;
        this.quantity = quantity;
    }
    
    public void setId(Long id){
        this.id = id;
    }
    
    public void setCartId(Long cartId){
        this.cartId = cartId;
    }
    
    public void setProductId(Long productId){
        this.productId = productId;
    }
    
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    
    public Long getId(){
        return this.id;
    }
    
    public Long getCartId(){
        return this.cartId;
    }
    
    public Long getProductId(){
        return this.productId;
    }
    
    public int getQuantity(){
        return this.quantity;
    }
}

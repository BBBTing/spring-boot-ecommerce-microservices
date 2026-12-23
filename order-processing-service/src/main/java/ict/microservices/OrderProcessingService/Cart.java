/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.OrderProcessingService;


/**
 *
 * @author himtinglee
 */
public class Cart {
    private Long cartId;
    private Product product;
    private int quantity;
    
    public Cart(Long cartId, Product product, int quantity){
        this.cartId = cartId;
        this.product = product;
        this.quantity = quantity;
    }
    
        public void setCartId(Long cartId){
        this.cartId = cartId;
    }
    
    public void setProduct(Product product){
        this.product = product;
    }
    
    public void setQuantity(int quantity){
        this.quantity = quantity;
    }
    
    public Long getCartId(){
        return this.cartId;
    }
    
    public Product getProduct(){
        return this.product;
    }
    
    public int getQuantity(){
        return this.quantity;
    }
}

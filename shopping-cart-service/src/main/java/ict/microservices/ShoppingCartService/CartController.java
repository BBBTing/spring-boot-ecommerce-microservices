/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.ShoppingCartService;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 *
 * @author himtinglee
 */
@RestController
public class CartController {
    private final CartService cartService;
    
    public CartController(CartService cartService){
        this.cartService = cartService;
    }
    
    @PostMapping("/cart")
    public Mono<Cart> addToCart(@RequestBody CartItem cartItem){
        return cartService.addToCart(cartItem);
    }
}

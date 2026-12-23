/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.ShoppingCartService;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 *
 * @author himtinglee
 */
@Service
public class CartService {
    private final WebClient webClient;
    
    public CartService(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl("http://localhost:8081").build();
    }
    
    public Mono<Cart> addToCart(CartItem cartItem){
        return webClient.get()
                .uri("/products/{id}",cartItem.getProductId())
                .retrieve()
                .bodyToMono(Product.class)
                .map(product -> new Cart(cartItem.getCartId(),product,cartItem.getQuantity()));
    }
}

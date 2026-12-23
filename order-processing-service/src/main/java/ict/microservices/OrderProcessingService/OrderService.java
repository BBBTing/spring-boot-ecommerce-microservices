/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.OrderProcessingService;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

/**
 *
 * @author himtinglee
 */
@Service
public class OrderService {
    private final WebClient webClient;
    
    public OrderService(WebClient.Builder webClientBuilder){
        this.webClient = webClientBuilder.baseUrl("http://localhost:8082").build();
    }
    
    public Mono<Order> placeOrder(OrderRequest orderRequest){
        return webClient.post()
                .uri("/cart")
                .bodyValue(new CartItem(orderRequest.getCartId(), orderRequest.getProductId(), orderRequest.getQuantity()))
                .retrieve()
                .bodyToMono(Cart.class)
                .map(cart -> new Order(1L, cart.getCartId(), cart.getProduct().getId(), cart.getQuantity()));
    }
}

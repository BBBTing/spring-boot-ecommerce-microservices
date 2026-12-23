package ict.microservices.ProductCatalogService;

import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author himtinglee
 */
@RestController
public class ProductControlloer {
    private final ProductService productService;
    
    public ProductControlloer(ProductService productService){
        this.productService = productService;
    }
    
    @GetMapping("/products")
    public List<Product> getAllProducts(){
        return productService.getAllProducts();
    }
    
    @GetMapping("/products/{id}")
    public Product getProduct(@PathVariable int id){
        return productService.getAllProducts().get(id);
    }
}

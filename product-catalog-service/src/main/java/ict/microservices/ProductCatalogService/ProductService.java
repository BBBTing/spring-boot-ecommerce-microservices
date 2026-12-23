/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ict.microservices.ProductCatalogService;

import java.util.Arrays;
import java.util.List;
import org.springframework.stereotype.Service;

/**
 *
 * @author himtinglee
 */
@Service
public class ProductService {
    private static final List<Product> PRODUCTS = Arrays.asList(
            new Product(1L,"Product One", 25.99),
            new Product(2L,"Product Two",15.99),
            new Product(3L,"Product Three", 7.99)
                    
    );
    
    public List<Product> getAllProducts(){
        return PRODUCTS;
    }
}

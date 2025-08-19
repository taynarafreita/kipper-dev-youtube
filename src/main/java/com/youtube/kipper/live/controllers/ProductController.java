package com.youtube.kipper.live.controllers;

import com.youtube.kipper.live.domain.dtos.ProductDtoRequest;
import com.youtube.kipper.live.entities.Product;
import com.youtube.kipper.live.services.ProductService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {
    
    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping()
    public ResponseEntity<Product> createProduct(@RequestBody @Valid ProductDtoRequest dtoRequest) {
        Product product = productService.createProduct(dtoRequest);

        return ResponseEntity.status(HttpStatus.CREATED).body(product);
    }

    @GetMapping
    public ResponseEntity<List<Product>> getAllProducts() {
        List<Product> allProducts = productService.getAllProducts();

        return ResponseEntity.ok(allProducts);
    }

    @PutMapping("/{productId}")
    public ResponseEntity<Void> updateProduct(@PathVariable("productId") String productId, @RequestBody ProductDtoRequest dtoRequest) {
        productService.updateProduct(productId, dtoRequest);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{productId}")
    public ResponseEntity<Void> deleteProduct(@PathVariable("productId") String productId) {
        productService.deleteProduct(productId);

        return ResponseEntity.noContent().build();
    }
}

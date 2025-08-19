package com.youtube.kipper.live.services;

import com.youtube.kipper.live.domain.dtos.ProductDtoRequest;
import com.youtube.kipper.live.entities.Product;
import com.youtube.kipper.live.repositories.ProductRepository;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public Product createProduct(ProductDtoRequest productDtoRequest) {
        Product product = new Product(productDtoRequest.name(), productDtoRequest.priceInCents());

        return productRepository.save(product);
    }

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    };

    @Transactional
    public void updateProduct(String productId, ProductDtoRequest dtoRequest) {
        UUID uuid = UUID.fromString(productId);

        Product product = productRepository.findById(uuid)
                .orElseThrow(() -> new EntityNotFoundException("Produto não encontrado"));

        product.setName(dtoRequest.name());
        product.setPriceInCents(dtoRequest.priceInCents());

    }

    public void deleteProduct(String productId) {
        UUID uuid = UUID.fromString(productId);

        boolean productExists = productRepository.existsById(uuid);

        if (productExists) {
            productRepository.deleteById(uuid);
        }
    }

}

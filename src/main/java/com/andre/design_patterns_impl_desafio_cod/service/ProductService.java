package com.andre.design_patterns_impl_desafio_cod.service;

import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.andre.design_patterns_impl_desafio_cod.model.Product;
import com.andre.design_patterns_impl_desafio_cod.repository.ProductRepository;

@Service
public class ProductService {
    
    @Autowired
    private ProductRepository productRepository;

    public void create(Product product) {
        productRepository.save(product);
    }

    public Iterable<Product> findAll() {
        return productRepository.findAll();
    }

    public Product findById(UUID id) {
        Optional<Product> product = productRepository.findById(id);
        
        if (product.isPresent()) {
            return product.get();
        } else {
            return null;
        }
    }

    public void update(UUID id, Product product) {
        Optional<Product> productBd = productRepository.findById(id);

        if (productBd.isPresent()) {
            productRepository.save(product);
        }
    }

    public void delete(UUID id) {
        productRepository.deleteById(id);
    }
    
}

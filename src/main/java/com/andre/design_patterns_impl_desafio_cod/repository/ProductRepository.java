package com.andre.design_patterns_impl_desafio_cod.repository;

import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.andre.design_patterns_impl_desafio_cod.model.Product;

@Repository
public interface ProductRepository extends JpaRepository<Product, UUID>{
    
}

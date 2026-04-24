package com.ims.demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ims.demo.model.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

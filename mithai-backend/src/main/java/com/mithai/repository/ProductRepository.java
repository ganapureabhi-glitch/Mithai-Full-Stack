package com.mithai.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.mithai.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {

}

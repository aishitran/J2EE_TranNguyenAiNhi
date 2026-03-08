package com.example.J2EE_BaiTap05.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.J2EE_BaiTap05.model.Product;

public interface ProductRepository extends JpaRepository<Product, Integer> {
}
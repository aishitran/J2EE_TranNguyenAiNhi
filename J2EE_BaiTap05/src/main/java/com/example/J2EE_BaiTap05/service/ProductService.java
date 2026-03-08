package com.example.J2EE_BaiTap05.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

import com.example.J2EE_BaiTap05.model.Product;
import com.example.J2EE_BaiTap05.repository.ProductRepository;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    // lấy tất cả sản phẩm
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    // lưu sản phẩm
    public void save(Product product) {
        productRepository.save(product);
    }

    // tìm theo id
    public Product getById(Integer id) {
        return productRepository.findById(id).orElse(null);
    }

    // xóa
    public void deleteById(Integer id) {
        productRepository.deleteById(id);
    }
    
}
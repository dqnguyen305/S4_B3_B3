package com.fis.demo.service;

import com.fis.demo.dto.ProductRequestDTO;
import com.fis.demo.dto.ProductResponseDTO;

import java.util.List;

public interface ProductService {
    ProductResponseDTO createProduct(ProductRequestDTO requestDTO);
    ProductResponseDTO getProductById(Long id);
    List<ProductResponseDTO> getAllProducts();
}
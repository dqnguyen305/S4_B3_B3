package com.fis.demo.controller;

import com.fis.demo.dto.ProductRequestDTO;
import com.fis.demo.dto.ProductResponseDTO;
import com.fis.demo.service.ProductService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    // 1. POST /api/v1/products: Tạo sản phẩm mới (Có kiểm tra Validation)
    @PostMapping
    public ResponseEntity<ProductResponseDTO> createProduct(@Valid @RequestBody ProductRequestDTO requestDTO) {
        ProductResponseDTO responseDTO = productService.createProduct(requestDTO);
        return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
    }

    // 2. GET /api/v1/products/{id}: Lấy chi tiết sản phẩm
    @GetMapping("/{id}")
    public ResponseEntity<ProductResponseDTO> getProductById(@PathVariable Long id) {
        ProductResponseDTO responseDTO = productService.getProductById(id);
        return ResponseEntity.ok(responseDTO);
    }

    // 3. GET /api/v1/products: Lấy danh sách toàn bộ sản phẩm
    @GetMapping
    public ResponseEntity<List<ProductResponseDTO>> getAllProducts() {
        List<ProductResponseDTO> responseDTOs = productService.getAllProducts();
        return ResponseEntity.ok(responseDTOs);
    }
}
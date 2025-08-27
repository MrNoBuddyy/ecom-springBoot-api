package com.vijay.ecom_project.service;

import com.vijay.ecom_project.dto.ProductCreateRequest;
import com.vijay.ecom_project.dto.ProductDTO;
import com.vijay.ecom_project.model.Product;
import com.vijay.ecom_project.repo.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    @Autowired
    private S3Service s3Service;
    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(int prodId) {
        return productRepository.findById(prodId).orElse(null);
    }

    public ResponseEntity<ProductDTO> addProduct( @Valid @RequestBody ProductCreateRequest request) throws IOException {
        ProductDTO createdProduct = productService.addProduct(request);
        return new ResponseEntity<>(createdProduct, HttpStatus.CREATED);
    }

    public Product updateProductById(int id, Product product) throws IOException {
        Product existingProduct = productRepository.findById(id).orElseThrow(()->new RuntimeException("Product not found"));
        existingProduct.setName(product.getName());
        existingProduct.setDescription(product.getDescription());
        existingProduct.setBrand(product.getBrand());
        existingProduct.setPrice(product.getPrice());
        existingProduct.setCategory(product.getCategory());
        existingProduct.setReleaseDate(product.getReleaseDate());
        existingProduct.setImageName(product.getImageName());
        existingProduct.setImageType(product.getImageType());
        existingProduct.setFileUrl(product.getFileUrl()); // S3 URL
        existingProduct.setProductAvailable(product.isProductAvailable());
        existingProduct.setQuantity(product.getQuantity());
        return productRepository.save(product);
    }

    public void deleteProductById(int id) {
        productRepository.deleteById(id);
    }

    public List<Product> searchProducts(String keyword) {
        return productRepository.searchProducts(keyword);
    }
}

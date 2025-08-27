package com.vijay.ecom_project.controller;

import com.vijay.ecom_project.model.Product;
import com.vijay.ecom_project.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;

@RestController
@CrossOrigin
@Validated
@RequestMapping("/api")
public class ProductController {
    @Autowired
    private ProductService productService;
    @RequestMapping("/")
    public String home(){
        return "Hello Buddy!!!";
    }
    @GetMapping("/products")
    public ResponseEntity<List<Product>> getAllProducts(){
        return new ResponseEntity<>(productService.getAllProducts(), HttpStatus.OK);
    }
    @GetMapping("/product/{prodId}")
    public ResponseEntity<Product> getProductById(@PathVariable int prodId){
        Product product = productService.getProductById(prodId);
        if(product!=null) {
            return new ResponseEntity<>(product, HttpStatus.OK);
        }else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }
    @PostMapping("/product")
    public ResponseEntity<?> addProduct(@RequestBody Product product){
        try{
            System.out.print("Product: "+product);

            Product addedProduct = productService.addProduct(product);
            return new ResponseEntity<>(addedProduct,HttpStatus.CREATED);
        }catch (Exception e){
            return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @GetMapping("/product/{productId}/image")
    public ResponseEntity<byte [] >getImageByProductId(@PathVariable  int productId){
        Product product = productService.getProductById(productId);
        if (product!=null) {
            return ResponseEntity.ok().contentType(MediaType.valueOf(product.getImageType())).build();
        }else{
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(("Image not found for product ID: " + productId).getBytes());
        }
    }
    @PutMapping("/product/{id}")
    public ResponseEntity<String> updateProductById(@PathVariable int id, @RequestBody Product product){
        try {
           Product updatedProduct = productService.updateProductById(id, product);
           if( updatedProduct!=null){
               return new ResponseEntity<>("Successfully updated the product",HttpStatus.OK);
           }else {
               return new ResponseEntity<>("Failed to update product",HttpStatus.BAD_REQUEST);
           }
        } catch (IOException e) {
            return new ResponseEntity<>("Failed to update product: " + e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
        }
    }
    @DeleteMapping("/product/{id}")
    public ResponseEntity<String>deleteProductById(@PathVariable int id){
        Product product = productService.getProductById(id);
        if(product!=null) {
            productService.deleteProductById(id);
            return  new ResponseEntity<>("Deleted", HttpStatus.OK);
        }else {
            return new ResponseEntity<>("Product not found", HttpStatus.NOT_FOUND);
        }
    }
    @GetMapping("/products/search")
    public ResponseEntity<List<Product>> searchProducts(@RequestParam String keyword){
        System.out.println("searching with "+ keyword);
        List<Product>products= productService.searchProducts(keyword);
        return new ResponseEntity<>(products,HttpStatus.OK);
    }

}

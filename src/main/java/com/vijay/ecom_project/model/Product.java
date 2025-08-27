package com.vijay.ecom_project.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;
//import lombok.*;

import java.time.LocalDate;
import java.util.Arrays;

@Entity
public class Product {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private int id;
    @NotBlank(message = "Product name is required")
    @Size(min = 2, max = 100, message = "Name must be between 2-100 characters")
    private String name;
    @Size(max = 500, message = "Description cannot exceed 500 characters")
    private String description;
    @NotBlank(message = "Brand is required")
    @Size(max = 50, message = "Brand name cannot exceed 50 characters")
    private String brand;
    private double price;
    private String category;
//    @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd-MM-yyyy")
    @Past(message = "Release date cannot be in the future")
    private LocalDate releaseDate;
    private String imageName;
    private String imageType;
    private String fileUrl;
    private boolean productAvailable;
    @Min(value = 0, message = "Stock quantity cannot be negative")
    @JsonProperty("quantity")
    private int stockQuantity;

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }


    public String getImageName() {
        return imageName;
    }

    public void setImageName(String imageName) {
        this.imageName = imageName;
    }

    public String getImageType() {
        return imageType;
    }

    public void setImageType(String imageType) {
        this.imageType = imageType;
    }


    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public  LocalDate getReleaseDate() {
        return releaseDate;
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = releaseDate;
    }

    public boolean isProductAvailable() {
        return productAvailable;
    }

    public void setProductAvailable(boolean productAvailable) {
        this.productAvailable = productAvailable;
    }

    public int getQuantity() {
        return stockQuantity;
    }

    public void setQuantity(int stockQuantity) {
        this.stockQuantity = stockQuantity;
    }

    public Product(){

    }
    public Product(int id, String name, String description, String brand, double price, String category, LocalDate releaseDate, String imageName, String imageType, String fileUrl, boolean productAvailable, int stockQuantity) {
        this.id = id;
        this.name = name;
        this.description = description;
        this.brand = brand;
        this.price = price;
        this.category = category;
        this.releaseDate = releaseDate;
        this.imageName = imageName;
        this.imageType = imageType;
        this.fileUrl = fileUrl;
        this.productAvailable = productAvailable;
        this.stockQuantity = stockQuantity;
    }

    @Override
    public String toString() {
        return "Product{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", brand='" + brand + '\'' +
                ", price=" + price +
                ", category='" + category + '\'' +
                ", releaseDate=" + releaseDate +
                ", imageName='" + imageName + '\'' +
                ", imageType='" + imageType + '\'' +
                ", fileUrl='" + fileUrl + '\'' +
                ", productAvailable=" + productAvailable +
                ", stockQuantity=" + stockQuantity +
                '}';
    }
}

package com.vijay.ecom_project.repo;

import com.vijay.ecom_project.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
    @Query("SELECT p FROM  Product p WHERE " +
            "LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%' )) OR " +
            "LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%' )) OR " +
            "LOWER(p.brand) LIKE LOWER(CONCAT('%', :keyword, '%' )) OR " +
            "LOWER(p.category) LIKE LOWER(CONCAT('%', :keyword, '%' ))"
    )

    /*
     * Here this Product comes from class name, and we can search for the attributes available for the class
     * This query is case-sensitive, stuck for 30 minutes due to the 'KEYWORD' instead of keyword the as passed in the
     * method param
     */
    List<Product> searchProducts(String keyword);
}

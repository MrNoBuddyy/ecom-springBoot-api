package com.vijay.ecom_project.repo;

import com.vijay.ecom_project.model.Users;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepo extends JpaRepository<Users,Integer> {
    Optional<Users>findByUsername(String username);
    Optional<Users>findByEmail(String email);
    boolean existsByUsername(String username);
    boolean existsByEmail(String email);


}

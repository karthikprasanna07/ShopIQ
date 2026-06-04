package com.shopiq.backend.repository;

import com.shopiq.backend.model.Cart;
import com.shopiq.backend.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CartRepository extends JpaRepository<Cart, Long> {

    // Find cart by user — Spring writes the SQL automatically
    Optional<Cart> findByUser(User user);
}
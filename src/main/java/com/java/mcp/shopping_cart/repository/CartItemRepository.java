package com.java.mcp.shopping_cart.repository;

import com.java.mcp.shopping_cart.entity.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, String> {
    CartItem findByProductId(String productId);
    void deleteByProductId(String productId);
}

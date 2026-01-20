package com.marvian.shopping_cart_mcp.repository;

import com.marvian.shopping_cart_mcp.model.CartItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Integer> {
    CartItem findByProductId(String productId);
    void deleteByProductId(String productId);

}

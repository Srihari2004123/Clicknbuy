package com.m15.clicknbuy.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.m15.clicknbuy.entity.CartItem;
import com.m15.clicknbuy.entity.User;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {

	List<CartItem> findByUser(User user);

	@org.springframework.transaction.annotation.Transactional
	@org.springframework.data.jpa.repository.Modifying
	@org.springframework.data.jpa.repository.Query("DELETE FROM CartItem c WHERE c.product.id = :productId")
	void deleteByProductId(@org.springframework.data.repository.query.Param("productId") Long productId);

}

package com.example.coupenEngine;

import com.example.coupenEngine.model.Cart;
import com.example.coupenEngine.model.Product;
import com.example.coupenEngine.model.User;
import com.example.coupenEngine.service.CartServiceImpl;
import com.example.coupenEngine.strategy.CouponDecorator;
import com.example.coupenEngine.strategy.DiscountCouponManager;
import com.example.coupenEngine.strategy.FlatDiscountCoupon;
import com.example.coupenEngine.strategy.PercentageDiscount;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.HashMap;

@SpringBootApplication
public class CouponEngineApplication {

    public static void main(String[] args) {
		CartServiceImpl cartService = new CartServiceImpl();
		Cart cart = new Cart("cartId1", "userId1", new HashMap<>(), 0, 0);
		User user = new User("userId1", "kushal", cart);

		Product product1 = new Product("productId1", "Amul Dark Chocolate", 200);
		Product product2 = new Product("productId2", "Amul Butter", 130);

		cartService.addItem(cart, product1, 5);
		cartService.addItem(cart, product2, 9);

		System.out.println("Current Cart Status" + cart);

		DiscountCouponManager discountCouponManager = new DiscountCouponManager();
		PercentageDiscount percentageDiscount = new PercentageDiscount(null);
		percentageDiscount.setPercentage(20);

		FlatDiscountCoupon flatDiscountCoupon = new FlatDiscountCoupon(percentageDiscount);
		flatDiscountCoupon.setFlatDiscount(500D);

		cart.setDiscountedPrice(Math.max(0, cart.getDiscountedPrice() - flatDiscountCoupon.totalDiscount(cart.getDiscountedPrice())));

		System.out.println("Current Cart Status" + cart);
	}

}

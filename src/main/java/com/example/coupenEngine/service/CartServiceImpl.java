package com.example.coupenEngine.service;

import com.example.coupenEngine.model.Cart;
import com.example.coupenEngine.model.Product;
import com.example.coupenEngine.model.User;
import org.springframework.stereotype.Service;

import java.util.Map;

/**
 * @author kushalsheth
 * @since 26/12/25
 */
@Service
public class CartServiceImpl implements CartService {
    @Override
    public void addItem(Cart cart, Product product, int quantity) {
        String productId = product.getProductId();
        Map<String, Integer> productIdVsQuantity = cart.getProductIdVsQuantity();

        if(productIdVsQuantity.containsKey(productId)) {
            productIdVsQuantity.put(productId, productIdVsQuantity.get(productId) + quantity);
        } else {
            productIdVsQuantity.put(productId, quantity);
        }

        cart.setOriginalTotalPrice(cart.getOriginalTotalPrice() + (product.getPrice() * quantity));
        cart.setDiscountedPrice(cart.getDiscountedPrice() + (product.getPrice() * quantity));
    }

    @Override
    public void applyDiscount(Cart cart, double discount) {
        double discountedPrice = cart.getDiscountedPrice();
        cart.setDiscountedPrice(discountedPrice - discount);
    }
}

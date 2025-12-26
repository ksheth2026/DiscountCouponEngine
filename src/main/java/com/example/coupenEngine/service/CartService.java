package com.example.coupenEngine.service;

import com.example.coupenEngine.model.Cart;
import com.example.coupenEngine.model.Product;
import com.example.coupenEngine.model.User;

/**
 * @author kushalsheth
 * @since 26/12/25
 */
public interface CartService {
    public void addItem(Cart cart, Product product, int quantity);
    public void applyDiscount(Cart cart, double discount);
}

package com.example.coupenEngine.model;

import java.util.List;
import java.util.Map;

/**
 * @author kushalsheth
 * @since 26/12/25
 */
public class Cart {
    private String cartId;
    private String userId;
    private Map<String, Integer> productIdVsQuantity;
    private double originalTotalPrice;
    private double discountedPrice;

    public Cart(String cartId, String userId, Map<String, Integer> productIdVsQuantity, double originalTotalPrice, double discountedPrice) {
        this.cartId = cartId;
        this.userId = userId;
        this.productIdVsQuantity = productIdVsQuantity;
        this.originalTotalPrice = originalTotalPrice;
        this.discountedPrice = discountedPrice;
    }

    public Cart(String cartId) {
        this.cartId = cartId;
    }

    public String getCartId() {
        return cartId;
    }

    public void setCartId(String cartId) {
        this.cartId = cartId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public Map<String, Integer> getProductIdVsQuantity() {
        return productIdVsQuantity;
    }

    public void setProductIdVsQuantity(Map<String, Integer> productIdVsQuantity) {
        this.productIdVsQuantity = productIdVsQuantity;
    }

    public double getOriginalTotalPrice() {
        return originalTotalPrice;
    }

    public void setOriginalTotalPrice(double originalTotalPrice) {
        this.originalTotalPrice = originalTotalPrice;
    }

    public double getDiscountedPrice() {
        return discountedPrice;
    }

    public void setDiscountedPrice(double discountedPrice) {
        this.discountedPrice = discountedPrice;
    }

    @Override
    public String toString() {
        return "Cart{" +
                "cartId='" + cartId + '\'' +
                ", userId='" + userId + '\'' +
                ", productIdVsQuantity=" + productIdVsQuantity +
                ", originalTotalPrice=" + originalTotalPrice +
                ", discountedPrice=" + discountedPrice +
                '}';
    }
}

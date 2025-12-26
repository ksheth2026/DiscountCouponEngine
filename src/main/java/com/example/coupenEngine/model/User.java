package com.example.coupenEngine.model;

/**
 * @author kushalsheth
 * @since 26/12/25
 */
public class User {
    private String id;
    private String username;
    private Cart cart;

    public User(String id, String username, Cart cart) {
        this.id = id;
        this.username = username;
        this.cart = cart;
    }

    public User() {
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Cart getCart() {
        return cart;
    }

    public void setCart(Cart cart) {
        this.cart = cart;
    }
}

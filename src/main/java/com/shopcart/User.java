/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.shopcart;

public class User {
    private String username;
    private Cart cart;

    public User(String username) {
        this.username = username;
        this.cart = new Cart();
    }

    public String getUsername() {
        return username;
    }

    public Cart getCart() {
        return cart;
    }
}

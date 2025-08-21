/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.shopcart;

import java.util.HashMap;
import java.util.Map;

public class ShopManager {
    private Map<Integer, Product> catalog;

    public ShopManager() {
        catalog = new HashMap<>();
        catalog.put(1, new Product(1, "Laptop", 15000.0, 10));
        catalog.put(2, new Product(2, "Mouse", 200.0, 50));
        catalog.put(3, new Product(3, "Keyboard", 400.0, 30));
    }

    public Product getProduct(int id) {
        return catalog.get(id);
    }

    public void displayCatalog() {
        System.out.println("Available Products:");
        for (Product p : catalog.values()) {
            System.out.println(p.getId() + " - " + p.getName() + " | Price: " 
                + p.getPrice() + " | Stock: " + p.getStock());
        }
    }
}

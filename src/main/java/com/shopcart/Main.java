/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.shopcart;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ShopManager shopManager = new ShopManager();
        Cart cart = new Cart();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Shop Menu ---");
            System.out.println("1. View Products");
            System.out.println("2. Add to Cart");
            System.out.println("3. Remove from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Checkout & Exit");
            System.out.print("Choose: ");
            
            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    shopManager.displayCatalog();
                    break;
                case 2:
                    System.out.print("Enter Product ID: ");
                    int pid = scanner.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = scanner.nextInt();
                    Product product = shopManager.getProduct(pid);
                    if (product != null && qty <= product.getStock()) {
                        cart.addItem(product, qty);
                        product.setStock(product.getStock() - qty);
                        System.out.println("Added to cart!");
                    } else {
                        System.out.println("Invalid product or not enough stock.");
                    }
                    break;
                case 3:
                    System.out.print("Enter Product ID to remove: ");
                    int rid = scanner.nextInt();
                    cart.removeItem(rid);
                    System.out.println("Removed from cart.");
                    break;
                case 4:
                    cart.displayCart();
                    break;
                case 5:
                    System.out.println("Final Cart:");
                    cart.displayCart();
                    System.out.println("Thanks for shopping!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}

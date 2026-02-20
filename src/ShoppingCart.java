package com.shoppingcart;

import java.util.ArrayList;

public class ShoppingCart {

    private ArrayList<Product> cart = new ArrayList<>();

    public void addProduct(Product product) {
        cart.add(product);
        System.out.println("Product added to cart!");
    }

    public void removeProduct(String productName) {
        boolean found = false;

        for (Product p : cart) {
            if (p.getName().equalsIgnoreCase(productName)) {
                cart.remove(p);
                found = true;
                System.out.println("Product removed!");
                break;
            }
        }

        if (!found) {
            System.out.println("Product not found!");
        }
    }

    public void displayCart() {
        if (cart.isEmpty()) {
            System.out.println("Cart is empty.");
            return;
        }

        System.out.println("\n---- Cart Items ----");
        for (Product p : cart) {
            System.out.println(p.getName() + " | Price: " + p.getPrice()
                    + " | Qty: " + p.getQuantity()
                    + " | Total: " + p.getTotalPrice());
        }
    }

    public double calculateTotal() {
        double total = 0;
        for (Product p : cart) {
            total += p.getTotalPrice();
        }
        return total;
    }
}
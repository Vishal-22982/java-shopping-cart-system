package com.shoppingcart;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ShoppingCart cart = new ShoppingCart();
        int choice;

        do {
            System.out.println("\n1. Add Product");
            System.out.println("2. Remove Product");
            System.out.println("3. View Cart");
            System.out.println("4. View Total Cost");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();

                    System.out.print("Price: ");
                    double price = sc.nextDouble();

                    System.out.print("Quantity: ");
                    int qty = sc.nextInt();

                    if(price <= 0 || qty <= 0)
                        System.out.println("Invalid input!");
                    else
                        cart.addProduct(new Product(name, price, qty));
                    break;

                case 2:
                    System.out.print("Enter product name: ");
                    String remove = sc.nextLine();
                    cart.removeProduct(remove);
                    break;

                case 3:
                    cart.displayCart();
                    break;

                case 4:
                    System.out.println("Total = " + cart.calculateTotal());
                    break;

                case 5:
                    System.out.println("Thank you!");
                    break;

                default:
                    System.out.println("Wrong choice!");
            }

        } while(choice != 5);
    }
}
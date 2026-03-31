package org.example;

import java.util.Scanner;

import static org.example.DB.customers;
import static org.example.DB.products;

public class Service {

    static Scanner scanner = new Scanner(System.in);
    static Scanner strScanner = new Scanner(System.in);


    static void run() {
        System.out.println(" welcome to our e-commerce service");
        System.out.println("please choose one of the following options:");

        while (true) {
            System.out.println("""
                    1. show all products
                    2. buy products
                    3. remove products
                    4,show basket
                    5. see total price
                    6. exit               
                    """);
            switch (new Scanner(System.in).nextInt()) {
                case 1 -> showProducts();
                case 2 -> buyProducts();
                case 3 -> removeProduct();
                case 4 -> showBasket();
                case 5 -> seeBasketTotalPrice();
                case 6->{
                    break;
                }
                default -> System.out.println("please choose one of the following options:");
            }
        }

    }

    private static void showBasket() {

    }

    private static void seeBasketTotalPrice() {
        for (Customer customer : DB.customers) {
            System.out.println(customer);
        }
        System.out.println("please choose one of the following options:");
        int choice1 = scanner.nextInt();
        customers[choice1].getBasket().getTotalPrice();

    }

    private static void buyProducts() {
        for (Customer customer : DB.customers) {
            System.out.println(customer);
            System.out.println("please choose one of the following options:");
            int choice1 = scanner.nextInt();
            Customer customer1 = customers[choice1];
            while (true) {
                for (Product product : products) {
                    System.out.println(product);

                }
                System.out.println("please choose one of the following options:");
                int choice2 = scanner.nextInt();
                if (customer1.getBasket().getProducts().length != 0) {
                    customer1.getBasket().addProduct(products[choice2]);
                }
                System.out.println("are you want to buy a product? (y/n):");
                String answer = strScanner.nextLine();
                if (answer.equals("n")) {
                    break;
                } else {
                    System.out.println("please choose one of the following options: if yoyu want to continue");
                }

            }

        }
    }


    private static void showProducts() {
        for (Product product : products) {
            System.out.println(product);
        }
    }

    private static void removeProduct() {
        for (Customer customer : DB.customers) {
            System.out.println(customer);
            }
        }



}





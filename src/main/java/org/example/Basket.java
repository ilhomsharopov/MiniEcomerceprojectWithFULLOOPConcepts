package org.example;

import java.util.Arrays;
import java.util.List;

public class Basket {
   private Product[] products;

    public Basket() {
    }

    public Basket(Product[] products) {
        this.products = products;
    }

    public Product[] getProducts() {
        return products;
    }

    public void setProducts(Product[] products) {
        this.products = products;
    }

    public void addProduct(Product product) {
        for (int i = 0; i < this.products.length; i++) {
            if (this.products[i]==null) {
                this.products[i] = product;
            } else  {
                System.out.println(" your basket already contains the products ");

            }
            break;
        }
    }


   public void getTotalPrice() {
        Double totalPrice = 0.0;
        for (int i = 0; i < this.products.length; i++) {
            if (this.products[i] != null) {
                totalPrice += this.products[i].getPrice();
            } else {
                break;
            }
        }
        System.out.println("Total price: " + totalPrice);
    }

   public void listProducts() {
        for (int i = 0; i < products.length; i++) {
        System.out.println(this.products[i]);}
   }

    @Override
    public String toString() {
        return "Basket{" +
                "products=" + Arrays.toString(products) +
                '}';
    }
}

package org.example;

public class Customer {
    String name;
    Basket basket;

    public Customer() {
    }

    public Customer(String name, Basket basket) {
        this.name = name;
        this.basket = basket;
    }

    public String getName() {
        return name;
    }

    public Basket getBasket() {
        return basket;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setBasket(Basket basket) {
        this.basket = basket;
    }

    public void buyProduct(Product product) {
        basket.addProduct(product);
    }

    public void showtProducts() {
        this.basket.listProducts();

    }


    @Override
    public String toString() {
        return "Customer{" +
                "name='" + name + '\'' +
                ", basket=" + basket +
                '}';
    }
}

package org.example;

public  abstract class Product {
    String name;
    double price;

    public Product(String name, Double price) {
        this.name = name;
        this.price = price;
    }

    abstract void getinfo();


    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    double getPrice() {
        return price;
    }

    String getName() {
        return name;
    }

    @Override
    public String toString() {
        return "Product{" +
                "name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}

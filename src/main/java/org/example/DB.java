package org.example;

import java.util.ArrayList;
import java.util.List;

public interface DB {


    Customer[] customers = new Customer[1];
    Product[] products = new Product[10];

    static void initDB() {

        customers[0] = new Customer("Ilhom",new Basket(new Product[5]));
        products[0] = new ElectronProduct("Noutbuk", 30000.0, "3");
        products[1] = new ElectronProduct("televizor", 20000.0, "2");
        products[2] = new FoodProduct("somsa", 2000.0, "12=06-2026");
        products[3] = new FoodProduct("manti", 2000.0, "12=06-2026");

    }

}

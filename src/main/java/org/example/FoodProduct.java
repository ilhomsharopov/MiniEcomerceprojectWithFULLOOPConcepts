package org.example;

public class FoodProduct extends Product{
    String expiredDate;

    public FoodProduct(String name , Double price,String expiredDate) {
        super(name,price);
        this.expiredDate = expiredDate;

    }

    public String getExpiredDate() {
        return expiredDate;
    }
    public void setExpiredDate(String expiredDate) {
        this.expiredDate = expiredDate;

    }

    @Override
    void getinfo() {
        System.out.println("ProductName:"+getName()+"ProductPrice:"+getPrice()+"Expired Date: " + expiredDate);
    }

    @Override
    public String toString() {
        return "FoodProduct{" +
                "  name='" + super.getName() + '\'' +
                ", price=" + super.getPrice() +
                ", expiredDate='" + expiredDate + '\'' +
                '}';
    }
}

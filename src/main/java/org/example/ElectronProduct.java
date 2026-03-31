package org.example;

public class ElectronProduct extends Product{
    String guarantee;



    public ElectronProduct(String name, Double price, String guarantee) {
        super(name, price);
        this.guarantee = guarantee;
    }

    public String getGuarantee() {
        return guarantee;
    }


    public void setGuarantee(String guarantee) {
        this.guarantee = guarantee;
    }

    @Override
    void getinfo() {
        System.out.println("ProductName:"+getName()+"ProductPrice:"+getPrice()+"Guarantee:"+guarantee);
    }

    @Override
    public String toString() {
        return "ElectronProduct{" +
                "  name= " + super.getName() + '\'' +
                ", price=" + super.getPrice() +
                ", guarantee= " + guarantee + '\'' +
                '}';
    }
}

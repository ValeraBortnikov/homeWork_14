package org.skypro.skyshop.product;

public class SimpleProduct extends Product {

    private int price;

    public SimpleProduct(String name, int price) {

        super(name);

        if (price <= 0){
            throw new IllegalArgumentException("Цена не может быть равно 0 и не может иметь отрицательное значение");
        }

        this.price = price;
    }

    @Override
    public String toString() {
        return this.getName() + ": " + this.price;
    }

    @Override
    public boolean isSpecial() {
        return false;
    }

    @Override
    public int getAmount() {
        return this.price;
    }
}

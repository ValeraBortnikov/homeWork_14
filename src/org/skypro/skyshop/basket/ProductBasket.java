package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.*;

public class ProductBasket {

    private HashMap<String, List<Product>> basket = new HashMap();
    private List<Product> deleteProducts = new LinkedList<>();

    // Метод добавления продукта в корзину
    public void addProduct(Product product) {
        //System.out.println("ProductBasket.addProduct");
        basket.computeIfAbsent(product.getName(), k -> new ArrayList<>()).add(product);
    }

    // Метод содержимого корзины
    public void basketInfo() {
        //System.out.println("ProductBasket.basketInfo");
        if (!isBasketEmpty()) {
            for (List<Product> products : basket.values()) {
                for (Product element : products) {
                    System.out.println("В корзине товар " + element.getName() + ": " + element.getAmount());
                }
            }
        } else {
            printEmptyBasket();
        }
    }

    // Метод получения общей стоимости корзины
    public int basketAmount() {
        //System.out.println("ProductBasket.basketAmount");
        int sum = 0;

        for (List<Product> products : basket.values()) {
            for (Product element : products) {
                sum += element.getAmount();
            }
        }

        return sum;
    }

    // Метод, который печатает итоговое содержимое корзины
    public void basketTotalInfo() {
        //System.out.println("ProductBasket.basketTotalInfo");

        int countIsSpecial = 0;

        if (isBasketEmpty()) {
            printEmptyBasket();
        } else {

            for (List<Product> products : basket.values()) {
                for (Product element : products) {
                    System.out.println(element.toString());
                    if (element.isSpecial()) {
                        countIsSpecial++;
                    }
                }
            }

            System.out.println("Итого: " + basketAmount());
            System.out.println("Специальных товаров: " + countIsSpecial);

        }
    }

    // Метод, проверяющий продукт в корзине по имени
    public boolean checkItemByName(String name) {
        //System.out.println("ProductBasket.checkItemByName");
        if (isBasketEmpty()) {
            return false;
        }
        return basket.containsKey(name);
    }

    // Метод проверки корзины
    boolean isBasketEmpty() {

        if (basket.isEmpty()) {
            return true;
        } else {
            return false;
        }

    }

    // Метод вывода сообщения пустой корзины
    void printEmptyBasket() {
        System.out.println("В корзине пусто");
    }

    // Метод очистки корзины
    public void trashBasket() {
        //System.out.println("ProductBasket.trashBasket");
        System.out.println(!isBasketEmpty());
        if (!isBasketEmpty()) {
            basket.clear();
        }

    }

    public void removeFromBasketByNameProduct(String name) {

        List<Product> removed = basket.remove(name);

        if (removed != null && !removed.isEmpty()) {
            deleteProducts.addAll(removed);
        } else {
            deleteProducts.clear();
            System.out.println("Список пуст");
        }

    }

    public void printRemovedProduct() {
        for (Product element : deleteProducts) {
            System.out.println(element.getName() + "(цена - " + element.getAmount() + ") удален из корзины");
        }
    }

}

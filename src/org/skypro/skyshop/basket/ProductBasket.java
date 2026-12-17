package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

public class ProductBasket {

    private List<Product> basket = new LinkedList<>();
    private List<Product> deleteProducts = new LinkedList<>();

    // Метод добавления продукта в корзину
    public void addProduct(Product product) {
        //System.out.println("ProductBasket.addProduct");
        basket.add(product);
    }

    // Метод содержимого корзины
    public void basketInfo() {
        //System.out.println("ProductBasket.basketInfo");
        if (!isBasketEmpty()) {
            for (Product element : basket) {
                System.out.println("В корзине товар " + element.getName() + ": " + element.getAmount());
            }
        } else {
            printEmptyBasket();
        }
    }

    // Метод получения общей стоимости корзины
    public int basketAmount() {
        //System.out.println("ProductBasket.basketAmount");
        int sum = 0;

        for (int i = 0; i < basket.size(); i++) {
            sum += basket.get(i).getAmount();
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

            for (Product element : basket) {
                System.out.println(element.toString());
                if (element.isSpecial()) {
                    countIsSpecial++;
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
        for (Product element : basket) {
            if (element.getName().equalsIgnoreCase(name)) {
                return true;
            }
        }
        return isBasketEmpty();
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
        Iterator<Product> iterator = basket.iterator();
        boolean checkQty = false;

        while (iterator.hasNext()) {
            Product element = iterator.next();
            if (element.getName().equals(name)) {
                deleteProducts.add(element);
                iterator.remove();
                checkQty = true;
            }
        }

        if (!checkQty) {
            deleteProducts.clear();
            System.out.println("Список пуст");
        }

    }

    public void printRemovedProduct() {
        Iterator<Product> iterator = deleteProducts.iterator();

        while (iterator.hasNext()) {
            Product element = iterator.next();
            System.out.println(element.getName() + "(цена - " + element.getAmount() + ") удален из корзины");
        }
    }

}

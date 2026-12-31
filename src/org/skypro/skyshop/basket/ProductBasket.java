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
            basket.values().stream()
                    .flatMap(Collection::stream)
                    .forEach(element ->
                            System.out.println("В корзине товар " + element.getName() + ": " + element.getAmount()));
        } else {
            printEmptyBasket();
        }
    }

    // Метод получения общей стоимости корзины
    public int basketAmount() {
        //System.out.println("ProductBasket.basketAmount");
        return basket.values().stream()
                .flatMap(Collection::stream)
                .mapToInt(Product::getAmount)
                .sum();
    }

    // Метод, который печатает итоговое содержимое корзины
    public void basketTotalInfo() {
        if (isBasketEmpty()) {
            printEmptyBasket();
        } else {
            basket.values().stream()
                    .flatMap(Collection::stream)
                    .forEach(element -> System.out.println(element.toString()));

            System.out.println("Итого: " + basketAmount());
            System.out.println("Специальных товаров: " + getSpecialCount());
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

        return basket.isEmpty();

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
        deleteProducts.forEach(element ->
                System.out.println(element.getName() + "(цена - " + element.getAmount() + ") удален из корзины"));
    }

    private long getSpecialCount() {
        return basket.values().stream()
                .flatMap(Collection::stream)
                .filter(Product::isSpecial)
                .count();
    }
}

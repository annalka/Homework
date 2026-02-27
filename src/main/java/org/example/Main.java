package org.example;

public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];

        // Заполняем массив объектами Product
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025",
                "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16 Pro", "15.03.2025",
                "Apple Inc.", "USA", 6999, false);
        productsArray[2] = new Product("Xiaomi 14T", "20.01.2025",
                "Xiaomi Corp.", "China", 3499, true);
        productsArray[3] = new Product("Google Pixel 9", "10.04.2025",
                "Google LLC", "USA", 4899, false);
        productsArray[4] = new Product("OnePlus 12", "05.02.2025",
                "OnePlus Technology", "China", 4299, true);

        for (Product product : productsArray) {
            product.printInfo();
        }
    }
}

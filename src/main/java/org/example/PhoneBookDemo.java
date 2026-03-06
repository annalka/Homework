package org.example;

public class PhoneBookDemo {
    public static void main(String[] args) {
        PhoneBook phoneBook = new PhoneBook();

        phoneBook.add("Иванов", "8-999-123-45-67");
        phoneBook.add("Петров", "8-987-654-32-10");
        phoneBook.add("Сидоров", "8-912-345-67-89");
        phoneBook.add("Иванов", "8-900-000-00-01"); // Второй номер для однофамильца
        phoneBook.add("Петров", "8-950-111-22-33"); // Второй номер для Петрова

        System.out.println("Номера для Иванова: " + phoneBook.get("Иванов"));
        System.out.println("Номера для Петрова: " + phoneBook.get("Петров"));
        System.out.println("Номера для Сидорова: " + phoneBook.get("Сидоров"));
        System.out.println("Номера для Смирнова: " + phoneBook.get("Смирнов")); // Фамилия отсутствует
    }
}


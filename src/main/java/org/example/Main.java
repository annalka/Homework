package org.example;

// Main.java
public class Main {
    public static void main(String[] args) {
        System.out.println("=== ТЕСТ 1: Корректный массив 4x4 ===");
        testCorrectArray();

        System.out.println("\n=== ТЕСТ 2: Массив неправильного размера ===");
        testWrongSizeArray();

        System.out.println("\n=== ТЕСТ 3: Массив с некорректными данными ===");
        testInvalidDataArray();

        System.out.println("\n=== ТЕСТ 4: Генерация ArrayIndexOutOfBoundsException ===");
        generateArrayIndexOutOfBoundsException();
    }

    private static void testCorrectArray() {
        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            int result = ArrayProcessor.processArray(correctArray);
            System.out.println("Сумма элементов: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }

    private static void testWrongSizeArray() {
        String[][] wrongSizeArray = {
                {"1", "2", "3"},
                {"4", "5", "6"},
                {"7", "8", "9"}
        };

        try {
            int result = ArrayProcessor.processArray(wrongSizeArray);
            System.out.println("Сумма элементов: " + result);
        } catch (MyArraySizeException e) {
            System.err.println("MyArraySizeException: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.err.println("MyArrayDataException: " + e.getMessage());
        }
    }

    private static void testInvalidDataArray() {
        String[][] invalidDataArray = {
                {"1", "2", "3", "4"},
                {"5", "abc", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        try {
            int result = ArrayProcessor.processArray(invalidDataArray);
            System.out.println("Сумма элементов: " + result);
        } catch (MyArraySizeException e) {
            System.err.println("MyArraySizeException: " + e.getMessage());
        } catch (MyArrayDataException e) {
            System.err.println("MyArrayDataException: " + e.getMessage());
        }
    }

    private static void generateArrayIndexOutOfBoundsException() {
        int[] array = {1, 2, 3, 4, 5};

        try {
            for (int i = 0; i <= array.length; i++) {
                System.out.println("Элемент " + i + ": " + array[i]);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            System.err.println("Пойман ArrayIndexOutOfBoundsException: " + e.getMessage());
            System.err.println("Попытка доступа к индексу за пределами массива.");
        }
    }
}



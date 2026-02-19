package org.example;

public class Main {

    public static void printThreeWords() {
        System.out.println("Orange");
        System.out.println("Banana");
        System.out.println("Apple");
    }

    public static void checkSumSign() {
        int a = 5;
        int b = -20;
        int sum = a + b;
        if (sum >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor() {
        int value = 50;
        if (value <= 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Жёлтый");
        } else {
            System.out.println("Зелёный");
        }
    }

    public static void compareNumbers() {
        int a = 7;
        int b = 3;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static boolean isSumInRange(int num1, int num2) {
        int sum = num1 + num2;
        return sum >= 10 && sum <= 20;
    }

    public static void printNumberSign(int number) {
        if (number >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }

    public static boolean isNegative(int number) {
        return number < 0;
    }

    public static void printStringMultipleTimes(String str, int times) {
        for (int i = 0; i < times; i++) {
            System.out.println(str);
        }
    }

    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    public static void invertArray() {
        int[] array = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < array.length; i++) {
            array[i] = 1 - array[i];
        }
        System.out.print("Инвертированный массив: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void fillArrayWithNumbers() {
        int[] array = new int[100];
        for (int i = 0; i < array.length; i++) {
            array[i] = i + 1;
        }
        System.out.print("Массив с числами от 1 до 100: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void multiplyNumbersLessThanSix() {
        int[] array = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < array.length; i++) {
            if (array[i] < 6) {
                array[i] *= 2;
            }
        }
        System.out.print("Массив после умножения чисел < 6 на 2: ");
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    public static void fillDiagonalWithOnes() {
        int size = 5;
        int[][] array = new int[size][size];
        for (int i = 0; i < size; i++) {
            array[i][i] = 1;
        }
        System.out.println("Двумерный массив с единицами на диагонали:");
        for (int[] row : array) {
            for (int num : row) {
                System.out.print(num + " ");
            }
            System.out.println();
        }
    }

    public static int[] createArray(int len, int initialValue) {
        int[] array = new int[len];
        for (int i = 0; i < len; i++) {
            array[i] = initialValue;
        }
        return array;
    }

    public static void main(String[] args) {
        // 1
        printThreeWords();
        System.out.println();

        // 2
        checkSumSign();
        System.out.println();

        // 3
        printColor();
        System.out.println();

        // 4
        compareNumbers();
        System.out.println();

        // 5
        System.out.println("isSumInRange(5, 6): " + isSumInRange(5, 6)); // true
        System.out.println("isSumInRange(1, 8): " + isSumInRange(1, 8)); // false
        System.out.println();

        // 6
        printNumberSign(10);  // положительное
        printNumberSign(-5);  // отрицательное
        printNumberSign(0);   // положительное
        System.out.println();

        // 7
        System.out.println("isNegative(10): " + isNegative(10)); // false
        System.out.println("isNegative(-5): " + isNegative(-5)); // true
        System.out.println("isNegative(0): " + isNegative(0));  // false
        System.out.println();

        // 8
        printStringMultipleTimes("Hello, Aston", 3);
        System.out.println();

        // 9
        System.out.println("2020 год високосный: " + isLeapYear(2020)); // true
        System.out.println("1900 год високосный: " + isLeapYear(1900)); // false
        System.out.println("2000 год високосный: " + isLeapYear(2000)); // true
        System.out.println();

        // 10
        invertArray();
        System.out.println();

        // 11
        fillArrayWithNumbers();
        System.out.println();

        // 12
        multiplyNumbersLessThanSix();
        System.out.println();

        // 13
        fillDiagonalWithOnes();
        System.out.println();

        // 14
        int[] newArray = createArray(5, 10);
        System.out.print("Созданный массив: ");
        for (int num : newArray) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}

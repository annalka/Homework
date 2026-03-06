package org.example;

// ArrayProcessor.java
public class ArrayProcessor {

    /**
     * Обрабатывает двумерный строковый массив 4x4: преобразует элементы в int и суммирует.
     *
     * @param array двумерный строковый массив размером 4x4
     * @return сумма всех элементов массива
     * @throws MyArraySizeException если размер массива не 4x4
     * @throws MyArrayDataException если элемент не может быть преобразован в int
     */
    public static int processArray(String[][] array) throws MyArraySizeException, MyArrayDataException {
        // Проверка размера массива
        if (array == null || array.length != 4) {
            throw new MyArraySizeException("Массив должен иметь размер 4x4. Текущий размер: " +
                    (array == null ? "null" : array.length + "x?"));
        }

        for (int i = 0; i < 4; i++) {
            if (array[i] == null || array[i].length != 4) {
                throw new MyArraySizeException("Массив должен иметь размер 4x4. Ошибка в строке " + i);
            }
        }

        int sum = 0;

        // Проход по всем элементам массива
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                try {
                    int value = Integer.parseInt(array[i][j]);
                    sum += value;
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException("Некорректные данные в ячейке [" + i + "][" + j + "]: " + array[i][j]);
                }
            }
        }

        return sum;
    }
}


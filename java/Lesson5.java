class Lesson5 {

    public static int arraySelect(String[][] array) throws MyArraySizeException, MyArrayDataException {
        if (array.length != 4) {
            throw new MyArraySizeException(
                    "Неверный размер массива. Ожидается 4 строки, получено: " + array.length
            );
        }

        for (int i = 0; i < array.length; i++) {
            if (array[i].length != 4) {
                throw new MyArraySizeException(
                        "Неверный размер массива. Строка " + i + " содержит " +
                                array[i].length + " элементов, ожидается 4"
                );
            }
        }
        System.out.println("Массив имеет размер 4x4. Проверка пройдена!");

        int sum = 0;

        for (int i = 0; i < array.length; i++) {
            for (int x = 0; x < array[i].length; x++) {
                try {
                    int number = Integer.parseInt(array[i][x]);
                    sum += number;
                } catch (NumberFormatException e) {
                    throw new MyArrayDataException(
                            "Неверные данные в ячейке [" + i + "][" + x + "]: '" +
                                    array[i][x] + "' - не является числом"
                    );
                }
            }
        }
        return sum;
    }

    public static void fourTask() {
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[-1]);
        } catch (
                ArrayIndexOutOfBoundsException e) {
            System.out.println("\n Отрицательный индекс: " + e.getMessage());
        }
    }
}


public class Main {
    public static void main(String[] args) {

        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"},
                {"13", "14", "15", "16"}
        };

        String[][] invalidDataArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "ten", "12"},
                {"13", "14", "15", "16"}
        };


        String[][] wrongSizeArray = {
                {"1", "2", "3", "4"},
                {"5", "6", "7", "8"},
                {"9", "10", "11", "12"}
        };


        try {
            System.out.println("Корректный массив");
            int result = Lesson5.arraySelect(correctArray);
            System.out.println("Сумма всех элементов: " + result);
            System.out.println("Ожидаемая сумма: 136");
            System.out.println();
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }


        try {
            System.out.println("Массив с строкой");
            int result = Lesson5.arraySelect(invalidDataArray);
            System.out.println("Сумма всех элементов: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        try {
            System.out.println("\n Массив с неправильным размером");
            int result = Lesson5.arraySelect(wrongSizeArray);
            System.out.println("Сумма всех элементов: " + result);
        } catch (MyArraySizeException | MyArrayDataException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }

        Lesson5.fourTask();
    }
}

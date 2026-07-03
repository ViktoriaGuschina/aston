import java.util.Arrays;

class Lesson2 {

    public static void printThreeWords() {
        String orange = "Orange";
        String banana = "Banana";
        String apple = "Apple";
        System.out.println(orange);
        System.out.println(banana);
        System.out.println(apple);
    }

    public static void checkSumSign(int a, int b) {
        a = 4;
        b = 5;
        if (a + b >= 0) {
            System.out.println("Сумма положительная");
        } else {
            System.out.println("Сумма отрицательная");
        }
    }

    public static void printColor(int value) {
        value = 8;
        if (value < 0) {
            System.out.println("Красный");
        } else if (value > 0 && value <= 100) {
            System.out.println("Красный");
        } else {
            System.out.println("Зеленый");
        }
    }

    public static void compareNumbers(int a, int b) {
        a = 9;
        b = 25;
        if (a >= b) {
            System.out.println("a >= b");
        } else {
            System.out.println("a < b");
        }
    }

    public static boolean fiveTask(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }

    public static void sixTask(int a) {
        if (a >= 0) {
            System.out.println("Положительное число");
        } else {
            System.out.println("Отрицательное число");
        }
    }

    public static boolean sevenTask(int a) {
        return a < 0;
    }

    public static void eightTask(int a, String b) {
        for (a = 3; a > 0; a--) {
            System.out.println(b);
        }
    }

    public static boolean nineTask(int year) {

        if (year % 400 == 0) {
            return true;
        }
        if (year % 100 == 0) {
            return false;
        }
        return year % 4 == 0;
    }

    public static void tenTask() {
        int[] arr = {1, 1, 0, 0, 1, 0, 1, 1, 0, 0};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 0) {
                arr[i] = 1;
            } else {
                arr[i] = 0;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void elevenTask() {
        int[] eleven = new int[100];
        for (int i = 1; i <= 100; i++) {
            eleven[i - 1] = i;
            System.out.println(i);
        }
    }

    public static void twelveTask() {
        int[] arr = {1, 5, 3, 2, 11, 4, 5, 2, 4, 8, 9, 1};
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] < 6) {
                arr[i] *= 2;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    public static void thirteenTask(int n) {
        int[][] arr = new int[n][n];
        for (int i = 0; i < n; i++) {
            arr[i][i] = 1;
            arr[i][n - 1 - i] = 1;
        }
        for (int[] row : arr) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public static int[] fourteenTask(int len, int initialValue) {
        int[] arr = new int[len];
        Arrays.fill(arr, initialValue);
        return arr;
    }
}


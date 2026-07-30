package lesson_4.task_2;

import java.awt.*;

public interface Shape {

    default double calculatePerimeter() {
        double[] sides = getSides();
        double perimeter = 0;
        for (double side : sides) {
            perimeter += side;
        }
        return perimeter;
    }

    default double[] getSides() {
        return new double[0];
    }

    default double calculateArea() {
        return 0;
    }

    Color getFillColor();

    Color getBorderColor();

    default void printInfo(String shapeName) {
        System.out.println(shapeName);
        System.out.println("Периметр: " + calculatePerimeter());
        System.out.println("Площадь: " + calculateArea());
        System.out.println("Цвет заливки: " + Shape.getColorName(getFillColor()));
        System.out.println("Цвет границы: " + Shape.getColorName(getBorderColor()));
        System.out.println();
    }

    static String getColorName(Color color) {
        if (color.equals(Color.RED)) return "Красный";
        if (color.equals(Color.BLUE)) return "Синий";
        if (color.equals(Color.GREEN)) return "Зеленый";
        if (color.equals(Color.YELLOW)) return "Желтый";
        if (color.equals(Color.ORANGE)) return "Оранжевый";
        if (color.equals(Color.MAGENTA)) return "Пурпурный";
        if (color.equals(Color.CYAN)) return "Голубой";
        if (color.equals(Color.PINK)) return "Розовый";
        if (color.equals(Color.GRAY)) return "Серый";
        if (color.equals(Color.BLACK)) return "Черный";
        if (color.equals(Color.WHITE)) return "Белый";
        return "Другой цвет (R:" + color.getRed() +
                ", G:" + color.getGreen() +
                ", B:" + color.getBlue() + ")";
    }
}
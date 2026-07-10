import lesson_4.task_1.Animal;
import lesson_4.task_1.Cat;
import lesson_4.task_1.Dog;
import lesson_4.task_2.Circle;
import lesson_4.task_2.Rectangle;
import lesson_4.task_2.Triangle;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        Dog Ben = new Dog("Ben");
        Ben.run(100);
        Ben.swim(50);
        System.out.println(Animal.getAnimalCount());

        List<Cat> cats = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            cats.add(new Cat("Свини" + i));
        }

        for (Cat cat : cats) {
            cat.eatFromABowl(10);
            System.out.println("Сытость кисы по имени " + cat.getName()
                    + " находится в " + cat.getSatiety());
        }

        Circle circle = new Circle(5.0, Color.RED, Color.BLACK);
        lesson_4.task_2.Rectangle rectangle = new Rectangle(4.0, 6.0, Color.BLUE, Color.ORANGE);
        Triangle triangle = new Triangle(3.0, 4.0, 5.0, Color.GREEN, Color.MAGENTA);

        // Вывод информации о фигурах
        circle.printInfo("Круг");
        rectangle.printInfo("Прямоугольник");
        triangle.printInfo("Треугольник");

        System.out.println(Animal.getAnimalCount());
    }
}

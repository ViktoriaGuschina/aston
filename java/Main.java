import lesson_4.task_1.Animal;
import lesson_4.task_1.Cat;
import lesson_4.task_1.Dog;
import lesson_4.task_2.Circle;
import lesson_4.task_2.Rectangle;
import lesson_4.task_2.Shape;
import lesson_4.task_2.Triangle;

import java.awt.*;

public class Main {
    public static void main(String[] args) {

        Cat cat1 = new Cat("Барсик");
        Cat cat2 = new Cat("Мурзик");
        Cat cat3 = new Cat("Пушок");
        Dog dog1 = new Dog("Бобик");

        cat1.run(150);
        cat1.run(250);
        dog1.run(400);
        dog1.run(600);

        cat1.swim(5);
        dog1.swim(5);
        dog1.swim(10);

        System.out.println("Всего животных: " + Animal.getAnimalCount());
        System.out.println("Котов: " + Cat.getCatsCount());
        System.out.println("Собак: " + Dog.getDogsCount());
        System.out.println("Еды в миске: " + Cat.atomicQuantityOfFoodInABowl.get());

        Cat[] cats = {cat1, cat2, cat3};
        cat1.eatFromABowl(20);
        cat2.eatFromABowl(40);
        cat3.eatFromABowl(100);
        System.out.println("Еды в миске после еды: " + Cat.atomicQuantityOfFoodInABowl.get());
        for (Cat cat : cats) {
            System.out.println(cat.getName() + " сыт? " + cat.getSatiety());
        }

        System.out.println("Добавляем 50 еды в миску");
        Cat.addFoodInABowl(50);
        System.out.println("Еды в миске: " + Cat.atomicQuantityOfFoodInABowl.get());
        cat3.eatFromABowl(30);
        System.out.println("Сытость " + cat3.getName() + " после добавления еды: " + cat3.getSatiety());

        Shape circle = new Circle(5, Color.YELLOW, Color.BLACK);
        Shape rectangle = new Rectangle(4, 6, Color.CYAN, Color.RED);
        Shape triangle = new Triangle(3, 4, 5, Color.GREEN, Color.BLUE);

        circle.printInfo("Круг");
        rectangle.printInfo("Прямоугольник");
        triangle.printInfo("Треугольник");
    }
}

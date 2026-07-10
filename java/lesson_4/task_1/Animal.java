package lesson_4.task_1;

import java.util.concurrent.atomic.AtomicInteger;

public class Animal {

    private final String name;
    protected static AtomicInteger animalsCount = new AtomicInteger(0);
    public Animal(String name) {
        this.name = name;
    }

    public void run(int obstacleLength) {
        System.out.println(name + " пробежал " + obstacleLength + " м");
    }

    public void swim(int obstacleLength) {
        System.out.println(name + " проплыл " + obstacleLength + " м");
    }

    public static int getAnimalCount() {
        return animalsCount.get();
    }

    public String getName() {
        return name;
    }
}


package lesson_4.task_1;

import java.util.concurrent.atomic.AtomicInteger;

public abstract class Animal {

    private final String name;
    // Переменная атомик так как при вызове из нескольких потоков на статичной переменной ты
    // получишь race condition, если бы она была final то тогда можно было бы обойтись без атомика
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


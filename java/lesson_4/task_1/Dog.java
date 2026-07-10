package lesson_4.task_1;

import java.util.concurrent.atomic.AtomicInteger;

public class Dog extends Animal {
    private static AtomicInteger dogsCount = new AtomicInteger(0);

    public Dog(String name) {
        super(name);
        dogsCount.incrementAndGet();
        animalsCount.incrementAndGet();
    }

    @Override
    public void run(int obstacleLength) {
        if (obstacleLength <= 500) {
            super.run(obstacleLength);
        }
    }

    @Override
    public void swim(int obstacleLength) {
        if (obstacleLength >= 10) {
            super.swim(obstacleLength);
        }
    }

    public static int getDogsCount() {
        return dogsCount.get();
    }
}

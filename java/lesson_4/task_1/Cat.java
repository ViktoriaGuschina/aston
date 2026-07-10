package lesson_4.task_1;

import java.util.concurrent.atomic.AtomicInteger;

public class Cat extends Animal {

    private static AtomicInteger catsCount = new AtomicInteger(0);
    private boolean satiety;;
public static AtomicInteger atomicQuantityOfFoodInABowl = new AtomicInteger(50);
    public Cat(String name) {
        super(name);
        catsCount.incrementAndGet();
        animalsCount.incrementAndGet();
    }

    public static int getCatsCount() {
        return catsCount.get();
    }

    @Override
    public void run(int obstacleLength) {
        if (obstacleLength <= 200) {
            super.run(obstacleLength);
        }
    }

    @Override
    public void swim(int obstacleLength) {
        System.out.println("Киса не умеет плавать");
    }

    public void eatFromABowl(int howMuchWantCatEat) {
        int quantityOfFoodInABowl = atomicQuantityOfFoodInABowl.get();
        if (quantityOfFoodInABowl - howMuchWantCatEat < 0) {
            System.out.println("Киса поесть не может");
        } else {
          atomicQuantityOfFoodInABowl.set(quantityOfFoodInABowl - howMuchWantCatEat);
          satiety = true;
                    System.out.println("Киса может поесть");
        }
    }

    public static void addFoodInABowl(int quantity){
       atomicQuantityOfFoodInABowl.set(atomicQuantityOfFoodInABowl.get()+quantity);
    }

    public boolean getSatiety() {
        return satiety;
    }

}


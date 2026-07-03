import java.util.Arrays;

import static lesson3.Product.buildProducts;

public class Main {
    public static void main(String[] args) {
        System.out.println(lesson3.Product.withdrawalOfProducts());
        System.out.println(Arrays.toString(buildProducts()));
        System.out.println(lesson3.Park.Info.attractions());
    }
}
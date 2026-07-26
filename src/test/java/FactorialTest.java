import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import static org.testng.Assert.*;

public class FactorialTest {

    @Test
    public void testFactorialOfZero() {
        assertEquals(main.Factorial.calculateFactorial(0), 1);
    }

    @Test
    public void testFactorialOfOne() {
        assertEquals(main.Factorial.calculateFactorial(1), 1);
    }

    @Test
    public void testFactorialOfFive() {
        assertEquals(main.Factorial.calculateFactorial(5), 120);
    }

    @Test
    public void testFactorialOfSeven() {
        assertEquals(main.Factorial.calculateFactorial(7), 5040);
    }

    @Test
    public void testFactorialOfTen() {
        assertEquals(main.Factorial.calculateFactorial(10), 3628800);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Факториал отрицательного числа не существует.")
    public void testNegativeNumberThrowsException() {
        main.Factorial.calculateFactorial(-5);
    }

    @DataProvider(name = "factorialData")
    public Object[][] factorialData() {
        return new Object[][] {
                {0, 1},
                {1, 1},
                {2, 2},
                {3, 6},
                {4, 24},
                {5, 120},
                {6, 720},
                {7, 5040},
                {8, 40320},
                {9, 362880},
                {10, 3628800}
        };
    }

    @Test(dataProvider = "factorialData")
    public void testFactorialWithDataProvider(int input, long expected) {
        assertEquals(main.Factorial.calculateFactorial(input), expected);
    }
}
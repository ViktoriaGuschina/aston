import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import static org.testng.Assert.*;

public class CalculatorTest {

    private static final double DELTA = 0.0001;

    @Test
    public void testAddition() {
        assertEquals(Calculator.calculate(7, '+', 3), 10.0, DELTA);
        assertEquals(Calculator.calculate(-5, '+', 3), -2.0, DELTA);
        assertEquals(Calculator.calculate(0, '+', 0), 0.0, DELTA);
    }

    @Test
    public void testSubtraction() {
        assertEquals(Calculator.calculate(7, '-', 3), 4.0, DELTA);
        assertEquals(Calculator.calculate(-5, '-', 3), -8.0, DELTA);
        assertEquals(Calculator.calculate(5, '-', 5), 0.0, DELTA);
    }

    @Test
    public void testMultiplication() {
        assertEquals(Calculator.calculate(7, '*', 3), 21.0, DELTA);
        assertEquals(Calculator.calculate(-5, '*', 3), -15.0, DELTA);
        assertEquals(Calculator.calculate(5, '*', 0), 0.0, DELTA);
    }

    @Test
    public void testDivision() {
        assertEquals(Calculator.calculate(15, '/', 5), 3.0, DELTA);
        assertEquals(Calculator.calculate(-5, '/', 2), -2.5, DELTA);
        assertEquals(Calculator.calculate(0, '/', 5), 0.0, DELTA);
    }

    @Test(expectedExceptions = ArithmeticException.class,
            expectedExceptionsMessageRegExp = "Деление на ноль невозможно!")
    public void testDivisionByZeroThrowsException() {
        Calculator.calculate(10, '/', 0);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Неизвестный оператор: \\^")
    public void testInvalidOperatorThrowsException() {
        Calculator.calculate(10, '^', 5);
    }

    @DataProvider(name = "additionData")
    public Object[][] additionData() {
        return new Object[][] {
                {5.0, 3.0, 8.0},
                {-5.0, 3.0, -2.0},
                {0.0, 0.0, 0.0},
                {100.0, -50.0, 50.0},
                {-10.0, -20.0, -30.0}
        };
    }

    @Test(dataProvider = "additionData")
    public void testAdditionWithDataProvider(double a, double b, double expected) {
        assertEquals(Calculator.calculate(a, '+', b), expected, DELTA);
    }

    @DataProvider(name = "divisionData")
    public Object[][] divisionData() {
        return new Object[][] {
                {10.0, 2.0, 5.0},
                {9.0, 3.0, 3.0},
                {7.0, 2.0, 3.5},
                {-10.0, 2.0, -5.0},
                {0.0, 5.0, 0.0}
        };
    }

    @Test(dataProvider = "divisionData")
    public void testDivisionWithDataProvider(double a, double b, double expected) {
        assertEquals(Calculator.calculate(a, '/', b), expected, DELTA);
    }

    @Test(groups = {"arithmetic"})
    public void testAllOperations() {
        assertEquals(Calculator.calculate(10, '+', 5), 15.0, DELTA);
        assertEquals(Calculator.calculate(10, '-', 5), 5.0, DELTA);
        assertEquals(Calculator.calculate(10, '*', 5), 50.0, DELTA);
        assertEquals(Calculator.calculate(10, '/', 5), 2.0, DELTA);
    }

    @Test
    public void testAdditionFirst() {
        assertEquals(Calculator.calculate(2, '+', 3), 5.0, DELTA);
    }

    @Test(dependsOnMethods = "testAdditionFirst")
    public void testMultiplicationDependsOnAddition() {
        assertEquals(Calculator.calculate(5, '*', 2), 10.0, DELTA);
    }
}
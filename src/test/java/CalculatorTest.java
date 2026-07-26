
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    @Test
    void testAddition() {
        assertEquals(10.0, Calculator.calculate(7, '+', 3), 0.0001);
        assertEquals(-2.0, Calculator.calculate(-5, '+', 3), 0.0001);
        assertEquals(0.0, Calculator.calculate(0, '+', 0), 0.0001);
    }

    @Test
    void testSubtraction() {
        assertEquals(4.0, Calculator.calculate(7, '-', 3), 0.0001);
        assertEquals(-8.0, Calculator.calculate(-5, '-', 3), 0.0001);
        assertEquals(0.0, Calculator.calculate(5, '-', 5), 0.0001);
    }

    @Test
    void testMultiplication() {
        assertEquals(21.0, Calculator.calculate(7, '*', 3), 0.0001);
        assertEquals(-15.0, Calculator.calculate(-5, '*', 3), 0.0001);
        assertEquals(0.0, Calculator.calculate(5, '*', 0), 0.0001);
    }

    @Test
    void testDivision() {
        assertEquals(3.0, Calculator.calculate(15, '/', 5), 0.0001);
        assertEquals(-2.5, Calculator.calculate(-5, '/', 2), 0.0001);
        assertEquals(0.0, Calculator.calculate(0, '/', 5), 0.0001);
    }

    @Test
    void testDivisionByZeroThrowsException() {
        assertThrows(ArithmeticException.class, () -> Calculator.calculate(10, '/', 0));
    }

    @Test
    void testInvalidOperatorThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> Calculator.calculate(10, '^', 5));
    }

    @Test
    void testIntegerPrecisionWithDouble() {
        assertEquals(2.5, Calculator.calculate(5, '/', 2), 0.0001);
    }
}
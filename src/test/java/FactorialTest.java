import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FactorialTest {

    @Test
    void testFactorialOfZero() {
        assertEquals(1, main.Factorial.calculateFactorial(0));
    }

    @Test
    void testFactorialOfOne() {
        assertEquals(1, main.Factorial.calculateFactorial(1));
    }

    @Test
    void testFactorialOfFive() {
        assertEquals(120, main.Factorial.calculateFactorial(5));
    }

    @Test
    void testFactorialOfSeven() {
        assertEquals(5040, main.Factorial.calculateFactorial(7));
    }

    @Test
    void testFactorialOfTen() {
        assertEquals(3628800, main.Factorial.calculateFactorial(10));
    }

    @Test
    void testNegativeNumberThrowsException() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> main.Factorial.calculateFactorial(-5)
        );
        assertEquals("Факториал отрицательного числа не существует.", exception.getMessage());
    }
}
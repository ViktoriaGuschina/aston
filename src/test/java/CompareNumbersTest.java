import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CompareNumbersTest {

    @Test
    void testFirstGreater() {
        assertEquals("10 больше, чем 5", CompareNumbers.compare(10, 5));
        assertEquals("0 больше, чем -1", CompareNumbers.compare(0, -1));
        assertEquals("5 больше, чем 3", CompareNumbers.compare(5, 3));
    }

    @Test
    void testFirstLess() {
        assertEquals("3 меньше, чем 7", CompareNumbers.compare(3, 7));
        assertEquals("-5 меньше, чем 0", CompareNumbers.compare(-5, 0));
        assertEquals("-10 меньше, чем -5", CompareNumbers.compare(-10, -5));
    }

    @Test
    void testEqual() {
        assertEquals("5 и 5 равны", CompareNumbers.compare(5, 5));
        assertEquals("0 и 0 равны", CompareNumbers.compare(0, 0));
        assertEquals("-7 и -7 равны", CompareNumbers.compare(-7, -7));
    }

    @Test
    void testLargeNumbers() {
        assertEquals("1000000 больше, чем 999999", CompareNumbers.compare(1000000, 999999));
        assertEquals("-1000000 меньше, чем -999999", CompareNumbers.compare(-1000000, -999999));
    }

    @Test
    void testWithZero() {
        assertEquals("0 меньше, чем 1", CompareNumbers.compare(0, 1));
        assertEquals("0 больше, чем -1", CompareNumbers.compare(0, -1));
    }
}
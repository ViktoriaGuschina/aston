import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleAreaTest {

    @Test
    void testEquilateralTriangle() {
        double area = TriangleArea.calculateArea(3, 3, 3);
        double expected = Math.sqrt(3) * 9 / 4;
        assertEquals(expected, area, 0.0001);
    }

    @Test
    void testRightTriangle() {
        double area = TriangleArea.calculateArea(3, 4, 5);
        assertEquals(6.0, area, 0.0001);
    }

    @Test
    void testIsoscelesTriangle() {
        double area = TriangleArea.calculateArea(5, 5, 6);
        assertEquals(12.0, area, 0.0001);
    }

    @Test
    void testScaleneTriangle() {
        double area = TriangleArea.calculateArea(7, 8, 9);
        double expected = Math.sqrt(12 * 5 * 4 * 3);
        assertEquals(expected, area, 0.0001);
    }

    @Test
    void testZeroSideThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.calculateArea(0, 4, 5));
    }

    @Test
    void testNegativeSideThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.calculateArea(-3, 4, 5));
    }

    @Test
    void testNonExistentTriangleThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.calculateArea(1, 1, 3));
    }

    @Test
    void testDegenerateTriangleThrowsException() {
        assertThrows(IllegalArgumentException.class, () -> TriangleArea.calculateArea(2, 3, 5));
    }
}
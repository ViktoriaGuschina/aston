import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import static org.testng.Assert.*;

public class TriangleAreaTest {

    private static final double DELTA = 0.0001;

    @Test
    public void testEquilateralTriangle() {
        double area = TriangleArea.calculateArea(3, 3, 3);
        double expected = Math.sqrt(3) * 9 / 4;
        assertEquals(area, expected, DELTA);
    }

    @Test
    public void testRightTriangle() {
        double area = TriangleArea.calculateArea(3, 4, 5);
        assertEquals(area, 6.0, DELTA);
    }

    @Test
    public void testIsoscelesTriangle() {
        double area = TriangleArea.calculateArea(5, 5, 6);
        assertEquals(area, 12.0, DELTA);
    }

    @Test
    public void testScaleneTriangle() {
        double area = TriangleArea.calculateArea(7, 8, 9);
        double expected = Math.sqrt(12 * 5 * 4 * 3);
        assertEquals(area, expected, DELTA);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Стороны должны быть положительными числами.")
    public void testZeroSideThrowsException() {
        TriangleArea.calculateArea(0, 4, 5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Стороны должны быть положительными числами.")
    public void testNegativeSideThrowsException() {
        TriangleArea.calculateArea(-3, 4, 5);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Треугольник с такими сторонами не существует.")
    public void testNonExistentTriangleThrowsException() {
        TriangleArea.calculateArea(1, 1, 3);
    }

    @Test(expectedExceptions = IllegalArgumentException.class,
            expectedExceptionsMessageRegExp = "Треугольник с такими сторонами не существует.")
    public void testDegenerateTriangleThrowsException() {
        TriangleArea.calculateArea(2, 3, 5);
    }

    @DataProvider(name = "validTriangleData")
    public Object[][] validTriangleData() {
        return new Object[][] {
                {3.0, 4.0, 5.0, 6.0},
                {5.0, 5.0, 6.0, 12.0},
                {7.0, 8.0, 9.0, Math.sqrt(12 * 5 * 4 * 3)},
                {3.0, 3.0, 3.0, Math.sqrt(3) * 9 / 4},
                {6.0, 8.0, 10.0, 24.0},
                {13.0, 14.0, 15.0, 84.0}
        };
    }

    @Test(dataProvider = "validTriangleData")
    public void testValidTriangles(double a, double b, double c, double expected) {
        double area = TriangleArea.calculateArea(a, b, c);
        assertEquals(area, expected, DELTA);
    }

    @DataProvider(name = "invalidTriangleData")
    public Object[][] invalidTriangleData() {
        return new Object[][] {
                {0.0, 4.0, 5.0},
                {-3.0, 4.0, 5.0},
                {1.0, 1.0, 3.0},
                {2.0, 3.0, 5.0},
                {10.0, 1.0, 2.0}
        };
    }

    @Test(dataProvider = "invalidTriangleData",
            expectedExceptions = IllegalArgumentException.class)
    public void testInvalidTrianglesThrowsException(double a, double b, double c) {
        TriangleArea.calculateArea(a, b, c);
    }
}
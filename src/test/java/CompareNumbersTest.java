import org.testng.annotations.Test;
import org.testng.annotations.DataProvider;
import static org.testng.Assert.*;

public class CompareNumbersTest {

    @Test
    public void testFirstGreater() {
        assertEquals(CompareNumbers.compare(10, 5), "10 больше, чем 5");
        assertEquals(CompareNumbers.compare(0, -1), "0 больше, чем -1");
        assertEquals(CompareNumbers.compare(5, 3), "5 больше, чем 3");
    }

    @Test
    public void testFirstLess() {
        assertEquals(CompareNumbers.compare(3, 7), "3 меньше, чем 7");
        assertEquals(CompareNumbers.compare(-5, 0), "-5 меньше, чем 0");
        assertEquals(CompareNumbers.compare(-10, -5), "-10 меньше, чем -5");
    }

    @Test
    public void testEqual() {
        assertEquals(CompareNumbers.compare(5, 5), "5 и 5 равны");
        assertEquals(CompareNumbers.compare(0, 0), "0 и 0 равны");
        assertEquals(CompareNumbers.compare(-7, -7), "-7 и -7 равны");
    }

    @Test
    public void testLargeNumbers() {
        assertEquals(CompareNumbers.compare(1000000, 999999), "1000000 больше, чем 999999");
        assertEquals(CompareNumbers.compare(-1000000, -999999), "-1000000 меньше, чем -999999");
    }

    @Test
    public void testWithZero() {
        assertEquals(CompareNumbers.compare(0, 1), "0 меньше, чем 1");
        assertEquals(CompareNumbers.compare(0, -1), "0 больше, чем -1");
    }

    @DataProvider(name = "comparisonData")
    public Object[][] comparisonData() {
        return new Object[][] {
                {10, 5, "10 больше, чем 5"},
                {3, 7, "3 меньше, чем 7"},
                {5, 5, "5 и 5 равны"},
                {0, -1, "0 больше, чем -1"},
                {-5, -10, "-5 больше, чем -10"},
                {-10, -5, "-10 меньше, чем -5"},
                {100, 100, "100 и 100 равны"},
                {-1, 0, "-1 меньше, чем 0"}
        };
    }

    @Test(dataProvider = "comparisonData")
    public void testComparisonWithDataProvider(int a, int b, String expected) {
        assertEquals(CompareNumbers.compare(a, b), expected);
    }

    @Test(groups = {"greater"})
    public void testGreaterGroup() {
        assertEquals(CompareNumbers.compare(10, 5), "10 больше, чем 5");
        assertEquals(CompareNumbers.compare(0, -1), "0 больше, чем -1");
        assertEquals(CompareNumbers.compare(5, 3), "5 больше, чем 3");
    }

    @Test(groups = {"less"})
    public void testLessGroup() {
        assertEquals(CompareNumbers.compare(3, 7), "3 меньше, чем 7");
        assertEquals(CompareNumbers.compare(-5, 0), "-5 меньше, чем 0");
    }

    @Test(groups = {"equal"})
    public void testEqualGroup() {
        assertEquals(CompareNumbers.compare(5, 5), "5 и 5 равны");
        assertEquals(CompareNumbers.compare(0, 0), "0 и 0 равны");
    }

    @Test
    public void testGreaterFirst() {
        assertTrue(CompareNumbers.compare(10, 5).contains("больше"));
    }

    @Test(dependsOnMethods = "testGreaterFirst")
    public void testLessAfterGreater() {
        assertTrue(CompareNumbers.compare(3, 7).contains("меньше"));
    }

    @Test(timeOut = 1000)
    public void testComparisonPerformance() {
        for (int i = 0; i < 1000; i++) {
            CompareNumbers.compare(i, i + 1);
        }
    }

    @Test(priority = 1)
    public void testFirstPriority() {
        assertEquals(CompareNumbers.compare(5, 3), "5 больше, чем 3");
    }

    @Test(priority = 2)
    public void testSecondPriority() {
        assertEquals(CompareNumbers.compare(3, 5), "3 меньше, чем 5");
    }

    @Test(priority = 3)
    public void testThirdPriority() {
        assertEquals(CompareNumbers.compare(5, 5), "5 и 5 равны");
    }
}
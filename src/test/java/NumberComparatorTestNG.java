import org.example.NumberComparator;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class NumberComparatorTestNG {

    @Test
    public void testFirstNumberGreater() {
        assertEquals(NumberComparator.compare(5, 3), 1,
                "Ожидалось, что 5 > 3 вернёт 1");
    }

    @Test
    public void testFirstNumberLess() {
        assertEquals(NumberComparator.compare(2, 8), -1,
                "Ожидалось, что 2 < 8 вернёт -1");
    }

    @Test
    public void testNumbersEqual() {
        assertEquals(NumberComparator.compare(7, 7), 0,
                "Ожидалось, что 7 == 7 вернёт 0");
    }

    @Test
    public void testNegativeNumbersFirstGreater() {
        assertEquals(NumberComparator.compare(-3, -5), 1,
                "Ожидалось, что -3 > -5 вернёт 1");
    }

    @Test
    public void testNegativeNumbersFirstLess() {
        assertEquals(NumberComparator.compare(-8, -2), -1,
                "Ожидалось, что -8 < -2 вернёт -1");
    }

    @Test
    public void testMixedSignsFirstPositive() {
        assertEquals(NumberComparator.compare(3, -2), 1,
                "Ожидалось, что 3 > -2 вернёт 1");
    }

    @Test
    public void testMixedSignsFirstNegative() {
        assertEquals(NumberComparator.compare(-5, 10), -1,
                "Ожидалось, что -5 < 10 вернёт -1");
    }

    @Test
    public void testZeroComparisonGreater() {
        assertEquals(NumberComparator.compare(5, 0), 1,
                "Ожидалось, что 5 > 0 вернёт 1");
    }

    @Test
    public void testZeroComparisonLess() {
        assertEquals(NumberComparator.compare(0, 8), -1,
                "Ожидалось, что 0 < 8 вернёт -1");
    }

    @Test
    public void testBothZero() {
        assertEquals(NumberComparator.compare(0, 0), 0,
                "Ожидалось, что 0 == 0 вернёт 0");
    }

    @Test
    public void testLargeNumbers() {
        assertEquals(NumberComparator.compare(1000000, 999999), 1,
                "Ожидалось, что большое число > меньшего вернёт 1");
    }
}

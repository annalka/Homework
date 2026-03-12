import org.example.NumberComparator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumberComparatorTest {

    @Test
    void testFirstNumberGreater() {
        assertEquals(1, NumberComparator.compare(5, 3));
    }

    @Test
    void testFirstNumberLess() {
        assertEquals(-1, NumberComparator.compare(2, 8));
    }

    @Test
    void testNumbersEqual() {
        assertEquals(0, NumberComparator.compare(7, 7));
    }
}

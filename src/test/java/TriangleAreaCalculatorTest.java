import org.example.TriangleAreaCalculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TriangleAreaCalculatorTest {

    @Test
    void testAreaWithPositiveValues() {
        assertEquals(6.0, TriangleAreaCalculator.calculateArea(3, 4), 0.001);
    }

    @Test
    void testAreaWithZeroBase() {
        assertThrows(IllegalArgumentException.class,
                () -> TriangleAreaCalculator.calculateArea(0, 5));
    }

    @Test
    void testAreaWithNegativeHeight() {
        assertThrows(IllegalArgumentException.class,
                () -> TriangleAreaCalculator.calculateArea(4, -2));
    }
}

import org.example.ArithmeticCalculator;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArithmeticCalculatorTest {
    @Test
    void testAddition() {
        assertEquals(5, ArithmeticCalculator.add(2, 3));
    }
    @Test
    void testSubtraction() {
        assertEquals(2, ArithmeticCalculator.subtract(5, 3));
    }
    @Test
    void testDivision() {
        assertEquals(2.5, ArithmeticCalculator.divide(5, 2), 0.001);
    }
    @Test
    void testDivisionByZero() {
        assertThrows(ArithmeticException.class,
                () -> ArithmeticCalculator.divide(5, 0));
    }
    @Test
    void testMultiplication() {
        assertEquals(15, ArithmeticCalculator.multiply(3, 5));
    }
}


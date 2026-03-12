import org.example.ArithmeticCalculator;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class ArithmeticCalculatorTestNG {

    @Test
    public void testAddition() {
        assertEquals(ArithmeticCalculator.add(10, 15), 25);
    }

    @Test
    public void testDivision() {
        assertEquals(ArithmeticCalculator.divide(10, 4), 2.5, 0.001);
    }

    @Test(expectedExceptions = ArithmeticException.class)
    public void testDivideByZero() {
        ArithmeticCalculator.divide(10, 0);
    }
}


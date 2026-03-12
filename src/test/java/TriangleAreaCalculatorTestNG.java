import org.example.TriangleAreaCalculator;
import org.testng.annotations.Test;
import static org.testng.Assert.*;

public class TriangleAreaCalculatorTestNG {

    @Test
    public void testAreaCalculation() {
        assertEquals(TriangleAreaCalculator.calculateArea(6, 4), 12.0, 0.001);
    }

    @Test(expectedExceptions = IllegalArgumentException.class)
    public void testNegativeBase() {
        TriangleAreaCalculator.calculateArea(-3, 5);
    }
}

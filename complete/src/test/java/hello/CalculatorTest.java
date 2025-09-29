package hello;


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CalculatorTest {
    private final CalculatorService calculator = new CalculatorService();

    @Test
    void testTrue() {
        double result = calculator.calculate("1+1");
        assertEquals(2.0, result, 0.0001);  /* тест проходить */
    }
    /*
    @Test
    void testFalse() {
        double result = calculator.calculate("5-1");
        assertEquals(2.0, result, 0.0001);  тест не проходить
    }
    */
}

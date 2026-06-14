import com.qatraning.Calculator;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CalculatorTest {
    Calculator calculator = new Calculator();

    @Test
    @DisplayName("3 ile 5 in cemi 8 olmalidir")
    void add(){
        int result = calculator.add(3,5);
        assertEquals(8,result); //8 gozleyirik
    }
    @Test
    void testSubtract(){
        int result = calculator.sub(3,5);
        assertEquals(-2,result);
    }
    @Test
    void testDivide(){
        int result = calculator.div(3,0);
        assertEquals(-2,result);
    }
}

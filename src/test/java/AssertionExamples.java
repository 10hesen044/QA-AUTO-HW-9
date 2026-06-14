import com.qatraning.Calculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AssertionExamples {
    Calculator calculator = new Calculator();

    @Test
    @DisplayName("Beraber olmamalidir")
    void testNotEquals(){
        assertNotEquals(0, calculator.add(1,2));
        //assertNotEquals("Salam", "Salam");
        assertNotEquals(3.15, 4.15);
    }

    @Test
    void testTrueFalse(){
        assertTrue(calculator.add(4,2)>5, "Netice 5 den boyuk olmalidir");
        assertFalse(calculator.add(3,7)<5, "Netice 5 den kicik olmalidir");

        String email = "hesen@gmail.com";
        assertTrue(email.contains("@"),"Emailde @ simvolu olmaldir");
    }

    // AssertNull

    @Test
    void testNull(){
        String name = "Hesen";
        assertNotNull(name, "Ad null olmamalidir");
    }

    @Test
    void testException(){
        assertThrows(ArithmeticException.class, () -> calculator.div(1,0));
    }

    @Test
    void testMultiple(){
        assertAll("Calculator testleri",
                ()-> assertEquals(8, calculator.add(3,5)),
                ()-> assertEquals(6, calculator.mul(2,3)),
                ()-> assertEquals(3, calculator.div(6,2)));
    }

    //assertEquals(a,b) - a==b
    //assertNotEquals(a,b) - a!=b
    //assertTrue(condition) - condition == true
    //assertFalse(condition) - condition == false
    //assertNull(obj) - obj == null  assertNull(User)
    //assertNull(obj) - obj != null  assertNotNull(User)
    //assertThrow(Ex , code) xeta atilir mi
    //assertAll (assertions) hamisini yoxla


}

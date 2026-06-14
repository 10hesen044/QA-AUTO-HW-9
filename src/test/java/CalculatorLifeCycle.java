import com.qatraning.Calculator;
import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class CalculatorLifeCycle {
    Calculator calculator;

    @BeforeAll
    static void beforeAll(){
        //butun testlerden evvel bir defe
        System.out.println(" === Database elaqesi acilir === ");
    }

    @AfterAll
    static void afterAll(){
        //butun testlerden sonra bir defe
        System.out.println(" === Database elaqesi baglanir === ");
    }

    @BeforeEach
    public void setup(){
        //Her testden evvel isleyecek
        calculator = new Calculator();
        System.out.println("----- Test basladi -----");
    }

    @AfterEach
    public void teardown(){
        //Her testden sonra
        calculator = null;
        System.out.println("----- Test bitdi -----");
    }

    @Test
    @DisplayName("Toplama testi")
    void testAdd(){
        System.out.println("testAdd icra olunur");
        assertEquals(10, calculator.add(4,6));
    }

    @Test
        @DisplayName("Cixma testi")
    void testSubstract(){
        System.out.println("testSubstract icra olunur");
        assertEquals(9, calculator.sub(18,9));
    }

    @Test
    @DisplayName("Bolme testi")
    void testDivide(){
        System.out.println("testDivide icra olunur");
        assertEquals(5, calculator.div(15,3));
    }

    @Test
    @DisplayName("Vurma testi")
    void testMultiply(){
        System.out.println("testMultiply icra olunur");
        assertEquals(45, calculator.mul(15,3));
    }

    @Test
    @DisplayName("Sifira bolme zamani xeta vermelidi")
    void testDivideByZero(){
        System.out.println("testDivideByZero icra olunur");
        assertThrows(ArithmeticException.class, () -> calculator.div(10, 0));
        //assertEquals(5, calculator.div(10,0));

    }





}



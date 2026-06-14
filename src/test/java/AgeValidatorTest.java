import com.qatraning.AgeValidator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class AgeValidatorTest {

    private AgeValidator ageValidator;

    @BeforeEach
    void setUp() {
        ageValidator = new AgeValidator();
    }

    @Test
    void testAdult() {
        assertEquals("Yetkindir",
                ageValidator.checkAge(19));
    }

    @Test
    void testNotAdult() {
        assertEquals("Yetkinlik yaşına çatmayıb",
                ageValidator.checkAge(15));
    }

    @Test
    void testNegativeAge() {
        assertThrows(IllegalArgumentException.class,
                () -> ageValidator.checkAge(-5));
    }

    @Test
    void testAgesTogether() {
        assertAll(

                () -> assertEquals("Yetkinlik yaşına çatmayıb",
                        ageValidator.checkAge(17)),

                () -> assertEquals("Yetkindir",
                        ageValidator.checkAge(18))

        );
    }
}
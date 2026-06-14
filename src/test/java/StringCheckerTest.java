import com.qatraning.StringChecker;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StringCheckerTest {

    private StringChecker stringChecker;

    @BeforeEach
    void setUp() {
        stringChecker = new StringChecker();
    }

    @Test
    void testIsEmptyNull() {
        assertTrue(stringChecker.isEmpty(null));
    }

    @Test
    void testIsEmptyEmptyString() {
        assertTrue(stringChecker.isEmpty(""));
    }

    @Test
    void testIsEmptySalam() {
        assertFalse(stringChecker.isEmpty("Salam"));
    }

    @Test
    void testStartsWithSal() {
        assertTrue(stringChecker.startsWith("Salam", "Sal"));
    }

    @Test
    void testStartsWithXyz() {
        assertFalse(stringChecker.startsWith("Salam", "AVS"));
    }
}
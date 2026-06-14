import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class ValueSourceExamples {
    //String deyerler
    @ParameterizedTest
    @DisplayName("Emailde @ simvolu olmalidir.")
    @ValueSource(strings = {"hesen@gmail.com", "test@mail.az", "hesen@yahoo.com"})
    void testEmailContainsAt(String email){
        assertTrue(email.contains("@"));
    }
    //3 defe icra olunur

    @ParameterizedTest
    @DisplayName("Yas musbet olmalidir.")
    @ValueSource(ints = {1,18,23,58,100})
    void testPositiveAge(int age){
        assertTrue(age>0);
    }

    @ParameterizedTest
    @DisplayName("Yas musbet olmalidir.")
    @ValueSource(booleans = {true,false})
    void testBooleanValues(boolean value){
        assertTrue(value);
    }

    @ParameterizedTest
    @NullAndEmptySource
    @DisplayName("Yas musbet olmalidir.")
    @ValueSource(strings = {" ", "\n"})
    void testBlankStrings(String input){
        assertTrue(input == null || input.trim().isEmpty());
    }
}

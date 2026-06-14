import com.qatraning.LoginService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.CsvFileSource;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CsvSourceExamples {

    @ParameterizedTest
    @DisplayName("Login ssenarileri")
    @CsvSource({
            "admin, admin123, Login was successfull",
            "admin, 123456, Password is incorrect",
            "Hesen, admin123, Username is incorrect"
    })
    void testLogin(String username, String password, String expectedMessage){
        LoginService service = new LoginService();
        String result = service.Login(username,password);
        assertEquals(expectedMessage, result);

    }

    @ParameterizedTest
    @DisplayName("Login - csv fayldan")
    @CsvFileSource(resources = "/login-data.csv", numLinesToSkip = 1)
    void testLoginCSV(String username, String password, String expectedMessage){
        LoginService service = new LoginService();
        String result = service.Login(username,password);
        assertEquals(expectedMessage, result);
    }

    @ParameterizedTest
    @MethodSource("validEmails")
    void testValidEmails(String email){
        assertTrue(email.contains("@"));
    }

    @ParameterizedTest
    @MethodSource("loginData")
    void testLogin2(String username, String password, String expectedMessage){
        LoginService service = new LoginService();
        String result = service.Login(username,password);
        assertEquals(expectedMessage, result);
    }

    public static Stream<String> validEmails(){
        return Stream.of(
                "Hesen@gmail.com",
                "Test@mail.az"
        );
    }

    public static Stream<Arguments> loginData(){
        return Stream.of(
                Arguments.of("admin","admin123","Login was successfull"),
                Arguments.of("hesen","admin123","Username is incorrect")
        );
    }

}

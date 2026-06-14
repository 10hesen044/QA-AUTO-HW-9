import com.qatraning.LoginService;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class LoginServiceTest {
    LoginService loginService = new LoginService();

    @Test
    @DisplayName("Valid Login")
    void testSuccessfulLogin(){
        String result = loginService.Login("admin", "admin123");
        assertEquals("Login was successfull",result);
    }

    @Test
    @DisplayName("Incorrect password")
    void testIncorrectPassword(){
        String result = loginService.Login("admin", "admin1234");
        assertEquals("Username or password is incorrect",result);
    }

    @Test
    @DisplayName("Incorrect username")
    void testIncorrectUsername(){
        String result = loginService.Login("hesen", "admin123");
        assertEquals("Username or password is incorrect",result);
    }

    @Test
    @DisplayName("Invalid email")
    void testInValidEmail(){
        assertFalse(LoginService.isValidEmail("hesen@gmailcom"));
        assertFalse(LoginService.isValidEmail("hesen123"));
        assertFalse(LoginService.isValidEmail(null));

    }

    @Test
    @DisplayName("Invalid email")
    void testValidEmail(){
        assertTrue(LoginService.isValidEmail("hesen@gmail.com"));
        assertTrue(LoginService.isValidEmail("hesen123@mail.az"));
    }

}


import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class Ex_01Test {
    @Test
    void TC01_validUsername() {
        String username = "user123";
        boolean result = Ex_01.isValidUsername(username);
        assertTrue(result);
    }
    @Test
    void TC02_usernameTooShort() {
        String username = "abc";
        boolean result = Ex_01.isValidUsername(username);
        assertFalse(result);
    }
    @Test
    void TC03_usernameContainsSpace() {
        String username = "user name";
        boolean result = Ex_01.isValidUsername(username);
        assertFalse(result);
    }
}

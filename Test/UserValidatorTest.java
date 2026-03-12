import btvn.UserValidator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class UserValidatorTest {
    UserValidator validator = new UserValidator();
    @Test
    void isValid1() {
        String username = "user123";
        boolean result = validator.isValid(username);
        assertTrue(result);
    }
    @Test
    void isValid2() {
        String username = "abc";
        boolean result = validator.isValid(username);
        assertFalse(result);
    }
    @Test
    void isValid3() {
        String username = "user 123";
        boolean result = validator.isValid(username);
        assertFalse(result);
    }
}

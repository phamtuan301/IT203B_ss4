import btvn.UserService;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class UserServiceTest {
    UserService userService = new UserService();
    @Test
    void checkRegistration1() {
        int age = 18;
        boolean result = userService.checkRegistration(age);
        assertTrue(result);
    }
    @Test
    void checkRegistration2() {
        int age = 17;
        boolean result = userService.checkRegistration(age);
        assertFalse(result);
    }
    @Test
    void checkRegistration3() {
        int age = -1;
        assertThrows(IllegalArgumentException.class, () -> userService.checkRegistration(age));
    }
}

import btvn.PasswordUtil;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
public class PasswordUtilTest {
    @Test
    void testEvaluatePasswordStrength() {
        assertAll("Password Tests",
                () -> assertEquals("Manh",
                        PasswordUtil.evaluatePasswordStrength("Abc123!@")),

                () -> assertEquals("Trung binh",
                        PasswordUtil.evaluatePasswordStrength("abc123!@")),

                () -> assertEquals("Trung binh",
                        PasswordUtil.evaluatePasswordStrength("ABC123!@")),

                () -> assertEquals("Trung binh",
                        PasswordUtil.evaluatePasswordStrength("Abcdef!@")),

                () -> assertEquals("Trung binh",
                        PasswordUtil.evaluatePasswordStrength("Abc12345")),

                () -> assertEquals("Yeu",
                        PasswordUtil.evaluatePasswordStrength("Ab1!")),

                () -> assertEquals("Yeu",
                        PasswordUtil.evaluatePasswordStrength("password")),

                () -> assertEquals("Yeu",
                        PasswordUtil.evaluatePasswordStrength("ABC12345"))
        );
    }
}
import btvn.UserProcessor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class UserProcessorTest {

    @Nested
    class UserProcessorTests {
        private UserProcessor processor;
        @BeforeEach
        void setUp () {
            processor = new UserProcessor();
        }
        @Test
        void process1 () {
            String email = "user@gmail.com";
            String result = processor.processEmail(email);
            assertEquals("user@gmail.com", result);

        }
        @Test
        void process2 () {
            String email = "usergmail.com";
            assertThrows(IllegalArgumentException.class, () -> processor.processEmail(email));
        }
        @Test
        void process3 () {
            String email = "user@";
            assertThrows(IllegalArgumentException.class, () -> processor.processEmail(email));
        }
        @Test
        void process4 () {
            String email = "User@Gmail.com";
            String result = processor.processEmail(email);
            assertEquals("user@gmail.com", result);
        }
    }
}

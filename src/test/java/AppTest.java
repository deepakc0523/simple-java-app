import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import org.junit.jupiter.api.Test;

public class AppTest {

    @Test
    void testAddition() {
        assertEquals(5, App.add(2, 3));
    }

    @Test
    void testSuccessfulAuthentication() {
        assertTrue(App.authenticate("admin", "password123", "123456"));
    }

    @Test
    void testUnauthorizedWrongPassword() {
        assertFalse(App.authenticate("admin", "wrong_pass", "123456"));
    }

    @Test
    void testUnauthorizedWrongOTP() {
        assertFalse(App.authenticate("admin", "password123", "000000"));
    }

    @Test
    void testUnauthorizedUserNotFound() {
        assertFalse(App.authenticate("unknown", "password123", "123456"));
    }

    @Test
    void testUnauthorizedNullFields() {
        assertFalse(App.authenticate(null, null, null));
    }
}
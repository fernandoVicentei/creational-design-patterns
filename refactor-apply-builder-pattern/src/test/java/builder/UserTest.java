package builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class UserTest {

    @Test
    void shouldCreateUserWithMandatoryFields() {
        User user = new User.Builder("Fernando", "fernando@email.com")
                .build();

        assertEquals("Fernando", user.getName());
        assertEquals("fernando@email.com", user.getEmail());
    }

    @Test
    void shouldUseDefaultValues() {
        User user = new User.Builder("Fernando", "fernando@email.com")
                .build();

        assertEquals(0, user.getAge());
        assertNull(user.getPhone());
        assertNull(user.getAddress());
        assertNull(user.getCompany());
        assertTrue(user.isActive());
    }

    @Test
    void shouldSetOptionalFields() {
        User user = new User.Builder("Fernando", "fernando@email.com")
                .age(26)
                .phone("600123456")
                .address("Barcelona")
                .company("Example Company")
                .active(true)
                .build();

        assertEquals(26, user.getAge());
        assertEquals("600123456", user.getPhone());
        assertEquals("Barcelona", user.getAddress());
        assertEquals("Example Company", user.getCompany());
        assertTrue(user.isActive());
    }

    @Test
    void shouldAllowSettingActiveToFalse() {
        User user = new User.Builder("Fernando", "fernando@email.com")
                .active(false)
                .build();

        assertFalse(user.isActive());
    }

    @Test
    void shouldAllowMethodChaining() {
        User user = new User.Builder("Fernando", "fernando@email.com")
                .age(26)
                .phone("600123456")
                .address("Barcelona")
                .company("Example Company")
                .active(false)
                .build();

        assertEquals("Fernando", user.getName());
        assertEquals("fernando@email.com", user.getEmail());
        assertEquals(26, user.getAge());
        assertEquals("600123456", user.getPhone());
        assertEquals("Barcelona", user.getAddress());
        assertEquals("Example Company", user.getCompany());
        assertFalse(user.isActive());
    }
}

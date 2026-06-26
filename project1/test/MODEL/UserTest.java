package MODEL;

import com.example.model.User;
import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.assertEquals;

public class UserTest {
    
    private User user;

    @Before
    public void setUp() {
        user = new User("testUser", "test@example.com", "password123", "user");
    }

    @Test
    public void testGetUsername() {
        assertEquals("testUser", user.getUsername());
    }

    @Test
    public void testSetUsername() {
        user.setUsername("newUser");
        assertEquals("newUser", user.getUsername());
    }

    @Test
    public void testGetEmail() {
        assertEquals("test@example.com", user.getEmail());
    }

    @Test
    public void testSetEmail() {
        user.setEmail("new@example.com");
        assertEquals("new@example.com", user.getEmail());
    }

    @Test
    public void testGetPassword() {
        assertEquals("password123", user.getPassword());
    }

    @Test
    public void testSetPassword() {
        user.setPassword("newPassword");
        assertEquals("newPassword", user.getPassword());
    }

    @Test
    public void testGetRole() {
        assertEquals("user", user.getRole());
    }

    @Test
    public void testSetRole() {
        user.setRole("admin");
        assertEquals("admin", user.getRole());
    }

    @Test
    public void testGetIdUser() {
        // The idUser should be null before it is set
        assertEquals(null, user.getIdUser());
    }

    @Test
    public void testSetIdUser() {
        user.setIdUser(1);
        assertEquals((Integer) 1, user.getIdUser());
    }
}

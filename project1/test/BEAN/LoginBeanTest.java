package BEAN;

import com.example.bean.LoginBean;
import com.example.dao.UserDAO;
import com.example.model.User;
import org.junit.Before;
import org.junit.Test;
import org.mockito.Mockito;

import static org.junit.Assert.*;   
import static org.mockito.Mockito.*;

public class LoginBeanTest {

    private LoginBean loginBean;
    private UserDAO mockUserDAO;

    @Before
    public void setUp() {
        loginBean = new LoginBean();
        mockUserDAO = Mockito.mock(UserDAO.class);
        loginBean.userDAO = mockUserDAO;
    }

    @Test
    public void testLoginWithInvalidUsername() {
        loginBean.setUsername("invalidUser");
        loginBean.setPassword("password");

        when(mockUserDAO.getUserByUsername("invalidUser")).thenReturn(null);

        String result = loginBean.login();

        assertNull(result);
        assertEquals("Invalid username or password", loginBean.getErrorMessage());
    }

    @Test
    public void testLoginWithInvalidPassword() {
        loginBean.setUsername("validUser");
        loginBean.setPassword("wrongPassword");

        User mockUser = new User();
        mockUser.setPassword("correctPassword");

        when(mockUserDAO.getUserByUsername("validUser")).thenReturn(mockUser);

        String result = loginBean.login();

        assertNull(result);
        assertEquals("Invalid username or password", loginBean.getErrorMessage());
    }

    @Test
    public void testLoginAsAdmin() {
        loginBean.setUsername("adminUser");
        loginBean.setPassword("adminPassword");

        User mockAdminUser = new User();
        mockAdminUser.setPassword("adminPassword");
        mockAdminUser.setRole("admin");

        when(mockUserDAO.getUserByUsername("adminUser")).thenReturn(mockAdminUser);

        String result = loginBean.login();
        assertEquals("admin.xhtml?faces-redirect=true", result);
        assertEquals(mockAdminUser, loginBean.getUser());
    }

    @Test
    public void testLoginAsRegularUser() {
        loginBean.setUsername("regularUser");
        loginBean.setPassword("userPassword");

        User mockRegularUser = new User();
        mockRegularUser.setPassword("userPassword");
        mockRegularUser.setRole("user");

        when(mockUserDAO.getUserByUsername("regularUser")).thenReturn(mockRegularUser);

        String result = loginBean.login();

        assertEquals("home.xhtml?faces-redirect=true", result);
        assertEquals(mockRegularUser, loginBean.getUser());
    }

    @Test
    public void testGetUsername() {
        String expectedUsername = "testUser";
        loginBean.setUsername(expectedUsername);

        String actualUsername = loginBean.getUsername();
        assertEquals(expectedUsername, actualUsername);
    }

    @Test
    public void testGetPassword() {
        String expectedPassword = "testPassword";
        loginBean.setPassword(expectedPassword);

        String actualPassword = loginBean.getPassword();
        assertEquals(expectedPassword, actualPassword);
    }

    @Test
    public void testSetUser() {
        User expectedUser = new User();
        expectedUser.setUsername("testUser");
        expectedUser.setPassword("testPassword");
        expectedUser.setRole("user");

        loginBean.setUser(expectedUser);
        User actualUser = loginBean.getUser();
        assertEquals(expectedUser, actualUser);
    }

    @Test
    public void testSetRole() {
        String expectedRole = "admin";
        loginBean.setRole(expectedRole);

        String actualRole = loginBean.getRole();
        assertEquals(expectedRole, actualRole);
    }

    @Test
    public void testGetRole() {
        String expectedRole = "admin";
        loginBean.setRole(expectedRole);

        String actualRole = loginBean.getRole();
        assertEquals(expectedRole, actualRole);
    }

    @Test
    public void testGetUsers() {
        String expectedUser = "testUser";
        loginBean.setUsers(expectedUser);

        String actualUser = loginBean.getUsers();
        assertEquals(expectedUser, actualUser);
    }

    @Test
    public void testSetUsers() {
        String expectedUser = "testUser";
        loginBean.setUsers(expectedUser);

        assertEquals(expectedUser, loginBean.getUsers());
    }
}

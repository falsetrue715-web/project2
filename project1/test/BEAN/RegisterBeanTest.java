package BEAN;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import com.example.bean.RegisterBean;
import com.example.dao.UserDAO;
import com.example.model.User;
import com.example.util.FacesContextWrapper;

public class RegisterBeanTest {

    @InjectMocks
    private RegisterBean registerBean;

    @Mock
    private UserDAO userDAO;

    @Mock
    private FacesContextWrapper facesContextWrapper;
    private Object result;

    @Before
    public void setUp() {
        registerBean = new RegisterBean(); 
        MockitoAnnotations.initMocks(this);
    }

    @Test
    public void testRegister_Success() {
        registerBean.setUsername("testuser");
        registerBean.setEmail("test@example.com");
        registerBean.setPassword("password123");
        registerBean.setConfirmPassword("password123");

        when(userDAO.saveUser(any(User.class))).thenReturn(true);

        String result = registerBean.register();

        assertEquals("login.xhtml?faces-redirect=true", result);
    }

    @Test
    public void testGetUsername() {
        String expectedUsername = "testuser";
        registerBean.setUsername(expectedUsername);
        String actualUsername = registerBean.getUsername();
        assertEquals(expectedUsername, actualUsername);
    }

    @Test
    public void testGetEmail() {
        String expectedEmail = "test@example.com";
        registerBean.setEmail(expectedEmail);
        String actualEmail = registerBean.getEmail();
        assertEquals(expectedEmail, actualEmail);
    }

    @Test
    public void testGetPassword() {
        String expectedPassword = "securePassword123";
        registerBean.setPassword(expectedPassword);
        String actualPassword = registerBean.getPassword();
        assertEquals(expectedPassword, actualPassword);
    }

    @Test
    public void testGetConfirmPassword() {
        String expectedConfirmPassword = "confirmPassword123";
        registerBean.setConfirmPassword(expectedConfirmPassword);
        String actualConfirmPassword = registerBean.getConfirmPassword();
        assertEquals(expectedConfirmPassword, actualConfirmPassword);
    }

    @Test
    public void testRegister_PasswordMismatch() {
        registerBean.setUsername("testuser");
        registerBean.setEmail("test@example.com");
        registerBean.setPassword("password123");
        registerBean.setConfirmPassword("password321");

        String result = registerBean.register();
        assertNull(result);

        ArgumentCaptor<FacesMessage> messageCaptor = ArgumentCaptor.forClass(FacesMessage.class);
        verify(facesContextWrapper).addMessage(eq(null), messageCaptor.capture());
        
        FacesMessage capturedMessage = messageCaptor.getValue();
        assertEquals(FacesMessage.SEVERITY_ERROR, capturedMessage.getSeverity());
        assertEquals("Password and Confirm Password do not match!", capturedMessage.getSummary());
    }

    @Test
    public void testRegister_Failure() {
        registerBean.setUsername("testuser");
        registerBean.setEmail("test@example.com");
        registerBean.setPassword("password123");
        registerBean.setConfirmPassword("password123");

        when(userDAO.saveUser(any(User.class))).thenReturn(false);

        String result = registerBean.register();
        assertNull(result);

        ArgumentCaptor<FacesMessage> messageCaptor = ArgumentCaptor.forClass(FacesMessage.class);
        verify(facesContextWrapper, times(1)).addMessage(eq(null), messageCaptor.capture());

        FacesMessage capturedMessage = messageCaptor.getValue();
        assertEquals(FacesMessage.SEVERITY_ERROR, capturedMessage.getSeverity());
        assertEquals("Registration failed", capturedMessage.getSummary());
    }
}

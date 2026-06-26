package UTIL;

import com.example.util.FacesContextWrapper;
import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;
import javax.validation.constraints.Min;
import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import static org.junit.Assert.*;
import org.mockito.InjectMocks;
import org.mockito.Mockito;

public class FacesContextWrapperTest {
    
    private final FacesContext facesContext = Mockito.mock(FacesContext.class);
    private final ExternalContext externalContext = Mockito.mock(ExternalContext.class);
    private final FacesMessage facesMessage = Mockito.mock(FacesMessage.class);
    private final String clientId = "test";

    @InjectMocks
    private FacesContextWrapper facesContextWrapper = new FacesContextWrapper(facesContext); 

    @Test
    public void testAddMessage() { 
        Mockito.doNothing().when(facesContext).addMessage(clientId, facesMessage);

        facesContextWrapper.addMessage(clientId, facesMessage);
        Mockito.verify(facesContext).addMessage(clientId, facesMessage);
    }
    
    @Test(expected = IllegalStateException.class)
    public void testAddMessageNullFaceContext() { 
        facesContextWrapper.setFacesContext(null);
        facesContextWrapper.addMessage(clientId, facesMessage);
        Mockito.verify(facesContext, Mockito.never()).addMessage(clientId, facesMessage);
    }

    @Test
    public void testGetExternalContext() {        
        Mockito.when(facesContext.getExternalContext()).thenReturn(externalContext);
        
        facesContextWrapper.setFacesContext(facesContext);
        final ExternalContext faceExternalContext = facesContextWrapper.getExternalContext();
        
        assertEquals(externalContext, faceExternalContext);
    }
}

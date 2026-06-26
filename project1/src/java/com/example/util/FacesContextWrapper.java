package com.example.util;

import javax.faces.application.FacesMessage;
import javax.faces.context.ExternalContext;
import javax.faces.context.FacesContext;

public class FacesContextWrapper {
    private FacesContext facesContext;

    // Constructor to initialize
    public FacesContextWrapper(FacesContext facesContext) {
        this.facesContext = facesContext;
    }

    public void addMessage(String clientId, FacesMessage message) {
        if (facesContext != null) {
            facesContext.addMessage(clientId, message);
        } else {
            throw new IllegalStateException("FacesContext is not initialized.");
        }
    }

    // Method to get the ExternalContext
    public ExternalContext getExternalContext() {
        return facesContext.getExternalContext();
    }

    // Setter for facesContext, if needed
    public void setFacesContext(FacesContext facesContext) {
        this.facesContext = facesContext;
    }
}

package com.example.bean;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.ViewScoped;
import javax.faces.context.FacesContext;
import javax.faces.application.FacesMessage;
import javax.faces.bean.SessionScoped;
import com.example.dao.UserDAO;
import com.example.model.User;
import com.example.util.FacesContextWrapper;

@ManagedBean
@ViewScoped
@SessionScoped

public class RegisterBean {
    private String username;
    private String email;
    private String password;
    private String confirmPassword;
    private Object stmt;
    public UserDAO userDAO = new UserDAO();

    private FacesContextWrapper facesContextWrapper;
    
    
    // Getter dan Setter untuk username
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    // Getter dan Setter untuk email
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // Getter dan Setter untuk password
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    // Getter dan Setter untuk confirmPassword
    public String getConfirmPassword() {
        return confirmPassword;
    }

    public void setConfirmPassword(String confirmPassword) {
        this.confirmPassword = confirmPassword;
    }
      
    // Metode untuk registrasi
   // Constructor
    public RegisterBean() {
        // Menginisialisasi facesContextWrapper dengan instansi baru
        this.facesContextWrapper = new FacesContextWrapper(FacesContext.getCurrentInstance());
    }
    
    // Metode untuk registrasi
    public String register() {
        if (!password.equals(confirmPassword)) {
            facesContextWrapper.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Password and Confirm Password do not match!", null));
            return null; // Tetap di halaman register
        }

        User newUser = new User(username, email, password, "user");
        boolean isSuccessful = userDAO.saveUser(newUser);
        
        if (isSuccessful) {
            return "login.xhtml?faces-redirect=true";
        }

        facesContextWrapper.addMessage(null, new FacesMessage(FacesMessage.SEVERITY_ERROR, "Registration failed", null));
        return null;
    }
    

}
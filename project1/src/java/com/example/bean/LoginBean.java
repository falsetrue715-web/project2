package com.example.bean;

import javax.faces.bean.ManagedBean;
import javax.faces.bean.SessionScoped;
import com.example.dao.UserDAO;
import com.example.model.User;



@ManagedBean
@SessionScoped
public class LoginBean {
    private String username;
    private String password;
    private String role;
    private String errorMessage;
    private String users;
    public UserDAO userDAO;
    private User user;

    //inisialisasi userDAO
    public LoginBean() {
        userDAO = new UserDAO(); 
    }


    // Getter Setter untuk username, email, password
    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }
    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getErrorMessage() {
        return errorMessage;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
   
    

public void setRole (String role) {
        this.role = role;
    }
    
    public String getRole (){
        return role;
    }

    // Metode login
// Metode login di LoginBean
   public String login() {
    User user = userDAO.getUserByUsername(username);
    
    if (user == null) {
        errorMessage = "Invalid username or password"; 
    } else if (!user.getPassword().equals(password)) { 
        // Use .equals() to compare strings, not "!="
        errorMessage = "Invalid username or password"; 
    } else {
        this.user = user;
        if (user.getRole().equals("admin")) {
            return "admin.xhtml?faces-redirect=true";
        } 
        
        return "home.xhtml?faces-redirect=true";
    }
    
    return null;
   }
   
       public String getUsers() {
        return users; // Ensure this returns a String
    }

    public void setUsers(String users) {
        this.users = users;
    }
}



package model;

public class User {
    
    // Instance variables
    protected String username;
    protected String password;
    
    // Constructor
    public User(String username, String password) {
        this.username = username;
        this.password = password;
    }
    
    // Getters
    public String getUsername() {
        return username;
    }
    
    public String getPassword() {
        return password;
    }
    
    // Setters
    public void setUsername(String username) {
        this.username = username;
    }
    
    public void setPassword(String password) {
        this.password = password;
    }
    
    // Login method
    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }
}


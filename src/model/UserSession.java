package model;

public class UserSession {
    private final String username;
    
    public UserSession(String username) {
        this.username = username;
    }

    public String getUsername() {
        return username;
    }
}

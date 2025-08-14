
package Projects;

import java.time.LocalDateTime;

public class User {
    private String id;
    private String name;
    private String username;
    private String password;
    private String email;
    private String phone;
    private String address;
    private UserType userType;
    private LocalDateTime registrationDate;
    private boolean isActive;
    private int rewardPoints;
    
    public User(String name, String username, String password, String email, String phone, String address, UserType userType) {
        this.id = generateUserId();
        this.name = name;
        this.username = username;
        this.password = password;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.userType = userType;
        this.registrationDate = LocalDateTime.now();
        this.isActive = true;
        this.rewardPoints = 0;
    }
    
    private String generateUserId() {
        return "USER_" + System.currentTimeMillis();
    }
    
    // Getters and Setters
    public String getId() { return id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
    public UserType getUserType() { return userType; }
    public void setUserType(UserType userType) { this.userType = userType; }
    public LocalDateTime getRegistrationDate() { return registrationDate; }
    public boolean isActive() { return isActive; }
    public void setActive(boolean active) { isActive = active; }
    public int getRewardPoints() { return rewardPoints; }
    public void addRewardPoints(int points) { this.rewardPoints += points; }
    
    public boolean authenticate(String password) {
        return this.password.equals(password) && this.isActive;
    }
    
    @Override
    public String toString() {
        return String.format("User{id='%s', name='%s', username='%s', userType=%s, isActive=%s, rewardPoints=%d}", 
                           id, name, username, userType, isActive, rewardPoints);
    }
} 
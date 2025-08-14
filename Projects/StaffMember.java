package Projects;

public class StaffMember extends User {
    private String role;
    private String vehicleId;
    private boolean isAvailable;
    
    public StaffMember(String name, String username, String password, String email, String phone, String role) {
        super(name, username, password, email, phone, "Staff Address", UserType.STAFF);
        this.role = role;
        this.vehicleId = "";
        this.isAvailable = true;
    }
    
    public String getRole() {
        return role;
    }
    
    public void setRole(String role) {
        this.role = role;
    }
    
    public String getVehicleId() {
        return vehicleId;
    }
    
    public void setVehicleId(String vehicleId) {
        this.vehicleId = vehicleId;
    }
    
    public boolean isAvailable() {
        return isAvailable;
    }
    
    public void setAvailable(boolean available) {
        isAvailable = available;
    }
    
    @Override
    public String toString() {
        return String.format("StaffMember{name='%s', role='%s', available=%s}", 
                           getName(), role, isAvailable);
    }
} 

package be.pxl.research.api.response;

import be.pxl.research.domain.UserRole;
import java.util.UUID;

public class UserDTO {

    private UUID id;
    private String email;
    private String username;
    private UserRole role;

    public UserDTO(UUID id, String email, String username, UserRole role) {
        this.id = id;
        this.email = email;
        this.username = username;
        this.role = role;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public UserRole getRole() {
        return role;
    }

    public void setRole(UserRole role) {
        this.role = role;
    }
}

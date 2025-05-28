package be.pxl.research.domain;

public enum UserRole {
    ADMIN("admin"),
    KEUKEN("keuken"),
    KASSA("kassa"),
    ZAAL("zaal"),
    KEUKENVERANTW("keukenverantw");

    private final String role;

    UserRole(String role) {
        this.role = role;
    }

    public String getRole() {
        return role;
    }
}
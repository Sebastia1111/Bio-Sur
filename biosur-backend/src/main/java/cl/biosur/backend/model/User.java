package cl.biosur.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.util.Set;

@Entity
@Table(name = "users")
public class User {

    // Roles permitidos en la plataforma BIOSURApp
    public static final String ROLE_ADMIN = "ADMIN";
    public static final String ROLE_SUPERVISOR = "SUPERVISOR";
    public static final String ROLE_OPERARIO = "OPERARIO";
    public static final String ROLE_CLIENTE = "CLIENTE";

    public static final Set<String> ALLOWED_ROLES = Set.of(
            ROLE_ADMIN,
            ROLE_SUPERVISOR,
            ROLE_OPERARIO,
            ROLE_CLIENTE
    );

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    private String fullName;

    private String phone;

    private String role = ROLE_OPERARIO;

    public User() {
    }

    public User(String email, String passwordHash, String fullName, String phone, String role) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.phone = phone;
        this.setRole(role);
    }

    public User(Long id, String email, String passwordHash, String fullName, String phone, String role) {
        this.id = id;
        this.email = email;
        this.passwordHash = passwordHash;
        this.fullName = fullName;
        this.phone = phone;
        this.setRole(role);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        if (role != null && ALLOWED_ROLES.contains(role.toUpperCase())) {
            this.role = role.toUpperCase();
        } else if (role != null && !role.isBlank()) {
            this.role = role.toUpperCase();
        } else {
            this.role = ROLE_OPERARIO;
        }
    }
}

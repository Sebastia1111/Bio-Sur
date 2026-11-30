package cl.biosur.backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "employees")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String rut;

    @Column(nullable = false)
    private String fullName;

    private String position;

    private String phone;

    private String email;

    private Boolean active = true;

    public Employee() {
    }

    public Employee(String rut, String fullName, String position, String phone, String email, Boolean active) {
        this.rut = rut;
        this.fullName = fullName;
        this.position = position;
        this.phone = phone;
        this.email = email;
        this.active = active != null ? active : true;
    }

    public Employee(Long id, String rut, String fullName, String position, String phone, String email, Boolean active) {
        this.id = id;
        this.rut = rut;
        this.fullName = fullName;
        this.position = position;
        this.phone = phone;
        this.email = email;
        this.active = active != null ? active : true;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getRut() {
        return rut;
    }

    public void setRut(String rut) {
        this.rut = rut;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}

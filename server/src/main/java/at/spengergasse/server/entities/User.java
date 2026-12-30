package at.spengergasse.server.entities;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import jakarta.persistence.*;


@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,          // Wir nutzen einen Namen (String) zur Unterscheidung
        include = JsonTypeInfo.As.PROPERTY,  // Das Typ-Feld ist eine Eigenschaft im JSON-Objekt
        property = "type"                    // Der Name des Feldes im JSON (kann heißen wie du willst, z.B. "type" oder "@class")
)
@JsonSubTypes({
        @JsonSubTypes.Type(value = User.class, name = "user"),
        @JsonSubTypes.Type(value = Doctor.class, name = "doctor"),
        @JsonSubTypes.Type(value = Patient.class, name = "patient")
})

@Entity
@Inheritance(strategy = InheritanceType.JOINED)
@Table(name = "users")
public class User{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Column(unique = true, nullable = false)
    private String email;
    private String password;
    private boolean active = true;

    @JsonIgnore
    public String getRole() {
        return switch (this.getClass().getSimpleName()) {
            case "Doctor" -> "DOCTOR";
            case "Patient" -> "PATIENT";
            case "Admin" -> "ADMIN";
            default -> "USER";
        };
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }
}

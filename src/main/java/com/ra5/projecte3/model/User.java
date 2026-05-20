package com.ra5.projecte3.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document(collection = "users")
public class User {

    /**
     * Identificador únic del document.
     * A MongoDB l'@Id és de tipus String (no Long com a JPA).
     * MongoDB el genera automàticament — NO cal @GeneratedValue.
     */
    @Id
    private String id;

    /**
     * Email de l'usuari. Ha de ser únic a la col·lecció.
     * @Indexed(unique = true) crea un índex únic a MongoDB per a aquest camp.
     */
    @Indexed(unique = true)
    private String email;

    /**
     * Nom d'usuari. Ha de ser únic a la col·lecció.
     */
    @Indexed(unique = true)
    private String username;

    // Nom de l'usuari
    private String firstName;

    // Cognoms de l'usuari
    private String lastName;

    // Contrasenya (text pla per a aquesta activitat)
    private String password;

    // Rol de l'usuari: TEACHER, STUDENT o FAMILIAR
    private Role role;

    // Data i hora de creació del document (s'assigna automàticament al crear)
    private LocalDateTime dataCreated;

    /**
     * Perfil acadèmic embegut dins del document User.
     * NO és @DBRef — es guarda com a subobjecte JSON dins del mateix document.
     * Pot ser null si l'usuari no té perfil acadèmic (ex: un FAMILIAR).
     */
    private AcademicProfile academicProfile;

    // Constructor buit necessari per a la deserialització de MongoDB
    public User() {}

    // --- Getters i Setters ---

    public String getId() {
        return id;
    }

    public void setId(String id) {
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

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public LocalDateTime getDataCreated() {
        return dataCreated;
    }

    public void setDataCreated(LocalDateTime dataCreated) {
        this.dataCreated = dataCreated;
    }

    public AcademicProfile getAcademicProfile() {
        return academicProfile;
    }

    public void setAcademicProfile(AcademicProfile academicProfile) {
        this.academicProfile = academicProfile;
    }
}

package com.ra5.projecte3.dto;

import com.ra5.projecte3.model.Role;

import java.time.LocalDateTime;

/**
 * DTO de resposta per a un usuari.
 * Aquest és l'objecte que retorna el Controller al client (JSON).
 * Mai retornem l'entitat User directament — sempre usem aquest DTO.
 *
 * Conté el perfil acadèmic com a AcademicProfileDTO aniuat (pot ser null).
 */
public class UserResponseDTO {

    // ID generat per MongoDB (String hexadecimal)
    private String id;

    // Nom de l'usuari
    private String firstName;

    // Cognoms de l'usuari
    private String lastName;

    // Email únic
    private String email;

    // Nom d'usuari únic
    private String username;

    // Rol: TEACHER, STUDENT o FAMILIAR
    private Role role;

    // Data de creació del document
    private LocalDateTime dataCreated;

    // Perfil acadèmic aniuat — pot ser null si l'usuari no en té
    private AcademicProfileDTO academicProfile;

    // Constructor buit
    public UserResponseDTO() {}

    // --- Getters i Setters ---

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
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

    public AcademicProfileDTO getAcademicProfile() {
        return academicProfile;
    }

    public void setAcademicProfile(AcademicProfileDTO academicProfile) {
        this.academicProfile = academicProfile;
    }
}

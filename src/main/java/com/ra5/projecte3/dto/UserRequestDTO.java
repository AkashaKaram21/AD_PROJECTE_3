package com.ra5.projecte3.dto;

import com.ra5.projecte3.model.Role;

/**
 * DTO de petició per crear o actualitzar un usuari.
 * Aquest és l'objecte que rep el Controller del client (JSON del body).
 *
 * NO inclou id ni dataCreated — aquests els gestiona el servidor.
 *
 * Els camps grade, course i observations són opcionals:
 * si grade no és null, el Mapper crearà un AcademicProfile i l'assignarà a l'usuari.
 */
public class UserRequestDTO {

    // Nom de l'usuari
    private String firstName;

    // Cognoms de l'usuari
    private String lastName;

    // Email (ha de ser únic)
    private String email;

    // Nom d'usuari (ha de ser únic)
    private String username;

    // Contrasenya (text pla per a aquesta activitat)
    private String password;

    // Rol: TEACHER, STUDENT o FAMILIAR
    private Role role;

    // --- Camps opcionals per al perfil acadèmic ---

    // Curs o nivell. Ex: "2n DAM"  (si és null, no es crea AcademicProfile)
    private String grade;

    // Any acadèmic. Ex: "2024-2025"
    private String course;

    // Observacions addicionals
    private String observations;

    // Constructor buit
    public UserRequestDTO() {}

    // --- Getters i Setters ---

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

    public String getGrade() {
        return grade;
    }

    public void setGrade(String grade) {
        this.grade = grade;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getObservations() {
        return observations;
    }

    public void setObservations(String observations) {
        this.observations = observations;
    }
}

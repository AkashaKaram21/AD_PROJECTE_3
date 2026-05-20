package com.ra5.projecte3.dto;

/**
 * DTO de resposta per al perfil acadèmic.
 * S'inclou aniuat dins de UserResponseDTO quan l'usuari té perfil acadèmic.
 * No s'usa mai directament com a resposta independent.
 */
public class AcademicProfileDTO {

    // Curs o nivell acadèmic. Ex: "2n DAM"
    private String grade;

    // Any acadèmic. Ex: "2024-2025"
    private String course;

    // Observacions addicionals
    private String observations;

    // Estat de la matrícula: "ACTIVE" o "INACTIVE"
    private String status;

    // Constructor buit
    public AcademicProfileDTO() {}

    // Constructor amb tots els camps
    public AcademicProfileDTO(String grade, String course, String observations, String status) {
        this.grade = grade;
        this.course = course;
        this.observations = observations;
        this.status = status;
    }

    // --- Getters i Setters ---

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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}

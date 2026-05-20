package com.ra5.projecte3.model;

/**
 * Classe que representa el perfil acadèmic d'un usuari.
 *
 * IMPORTANT: Aquesta classe NO porta @Document perquè no és una col·lecció independent.
 * S'embeu directament dins del document User a MongoDB.
 * Quan Mongo guarda un User, serialitza aquest objecte com a subobjecte JSON aniuat.
 */
public class AcademicProfile {

    // Curs o nivell acadèmic. Ex: "2n DAM"
    private String grade;

    // Any acadèmic. Ex: "2024-2025"
    private String course;

    // Observacions addicionals sobre l'alumne
    private String observations;

    // Estat de la matrícula. Ex: "ACTIVE" o "INACTIVE"
    private String status;

    // Constructor buit necessari per a la deserialització de MongoDB
    public AcademicProfile() {}

    // Constructor amb tots els camps
    public AcademicProfile(String grade, String course, String observations, String status) {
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

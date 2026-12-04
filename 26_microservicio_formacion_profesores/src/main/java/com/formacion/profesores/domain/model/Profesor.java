package com.formacion.profesores.domain.model;

public class Profesor {
    private String dni;
    private String nombre;
    private boolean disponible;
    private String tematica;

    public Profesor(String dni, String nombre, boolean disponible, String tematica) {
        this.dni = dni;
        this.nombre = nombre;
        this.disponible = disponible;
        this.tematica = tematica;
    }

    public String getDni() {
        return dni;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public String getTematica() {
        return tematica;
    }

    public void setTematica(String tematica) {
        this.tematica = tematica;
    }
}

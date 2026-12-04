package com.formacion.aulas.domain.model;

public class Aula {
    private int idAula;
    private int capacidad;
    private boolean ocupada;

    public Aula(int idAula, int capacidad, boolean ocupada) {
        this.idAula = idAula;
        this.capacidad = capacidad;
        this.ocupada = ocupada;
    }

    public int getIdAula() {
        return idAula;
    }

    public void setIdAula(int idAula) {
        this.idAula = idAula;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public void setCapacidad(int capacidad) {
        this.capacidad = capacidad;
    }

    public boolean isOcupada() {
        return ocupada;
    }

    public void setOcupada(boolean ocupada) {
        this.ocupada = ocupada;
    }
}

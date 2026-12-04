package com.formacion.domain.model;

import java.util.ArrayList;
import java.util.List;

import com.formacion.domain.event.ReservaEvent;
import com.formacion.domain.event.ReservaObserver;

public class Curso {
	private final Long id;
	private String nombre;
	private Dinero precio;
	private int plazasDisponibles;
	private List<ReservaObserver> observers=new ArrayList<ReservaObserver>(); 
    public Curso(Long id,String nombre,Dinero precio,int plazasDisponibles) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID no válido");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                "El nombre es obligatorio"
            );
        }

        if (plazasDisponibles < 0) {
            throw new IllegalArgumentException(
                "Las plazas no pueden ser negativas"
            );
        }

        this.id = id;
        this.nombre = nombre;
        this.precio = precio;
        this.plazasDisponibles = plazasDisponibles;
    }
    public void registrarObserver(ReservaObserver observer) {
    	observers.add(observer);
    }
    //método de negocio
    public void reservarPlaza() {

        if (plazasDisponibles <= 0) {
            throw new IllegalStateException(
                "No hay plazas disponibles"
            );
        }

        plazasDisponibles--;
        notifyObservers();
    }

    private void notifyObservers() {
    	ReservaEvent event=new ReservaEvent(nombre, plazasDisponibles);
    	observers.forEach(ob->ob.handle(event));
    }
    public void liberarPlaza() {
        plazasDisponibles++;
    }

    public boolean tienePlazasDisponibles() {
        return plazasDisponibles > 0;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Dinero getPrecio() {
        return precio;
    }

    public int getPlazasDisponibles() {
        return plazasDisponibles;
    }	
}

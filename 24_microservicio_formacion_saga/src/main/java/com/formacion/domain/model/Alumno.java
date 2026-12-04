package com.formacion.domain.model;

public class Alumno {
	private Long id;
	private String nombre;
	private Email email;
	private boolean habilitado;
    public Alumno(
            Long id,
            String nombre,
            Email email,
            boolean habilitado) {

        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID no válido");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException(
                "El nombre es obligatorio"
            );
        }

        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.habilitado = habilitado;
    }

    public boolean estaHabilitado() {
        return habilitado;
    }
    //método de negocio
    public void habilitar() {
        habilitado = true;
    }
    //método de negocio
    public void deshabilitar() {
        habilitado = false;
    }

    public Long getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public Email getEmail() {
        return email;
    }

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public void setEmail(Email email) {
		this.email = email;
	}	
    
    
	
}

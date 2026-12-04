package com.formacion.domain.model;

public class Matricula {
	private final Long id;
	private final Long alumnoId;
	private final Long cursoId;
	private final Dinero importe;
	private EstadoMatricula estado;
    public Matricula(Long id, Long alumnoId,Long cursoId,Dinero importe) {
    	//validación de datos de entrada pendiente....
        this.id = id;
        this.alumnoId = alumnoId;
        this.cursoId = cursoId;
        this.importe = importe;
        this.estado = EstadoMatricula.PENDIENTE;
    }
    public Matricula(Long id, Long alumnoId,Long cursoId,Dinero importe,EstadoMatricula estadoMatricula) {
    	//validación de datos de entrada pendiente....
        this.id = id;
        this.alumnoId = alumnoId;
        this.cursoId = cursoId;
        this.importe = importe;
        this.estado = estadoMatricula;
    }
    //método de negocio
    public void confirmar() {

        if (estado != EstadoMatricula.PENDIENTE) {
            throw new IllegalStateException(
                "Solo se pueden confirmar matrículas pendientes"
            );
        }

        estado = EstadoMatricula.CONFIRMADA;
    }
    //método de negocio
    /*
     * Devuelve true si la matrícula estaba confirmada.
     * En ese caso, al cancelar habrá que liberar una plaza.
     */
    public boolean cancelar() {

        if (estado == EstadoMatricula.CANCELADA) {
            throw new IllegalStateException(
                "La matrícula ya está cancelada"
            );
        }

        boolean estabaConfirmada =(estado == EstadoMatricula.CONFIRMADA);

        estado = EstadoMatricula.CANCELADA;

        return estabaConfirmada;
    }

    public Long getId() {
        return id;
    }

    public Long getAlumnoId() {
        return alumnoId;
    }

    public Long getCursoId() {
        return cursoId;
    }

    public Dinero getImporte() {
        return importe;
    }

    public EstadoMatricula getEstado() {
        return estado;
    }	
}

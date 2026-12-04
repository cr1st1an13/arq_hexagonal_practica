package com.formacion.profesores.infraestructure.adapter.in.rest.dtos;

/**
 * DTO de entrada/salida del adaptador REST.
 * Desacopla el contrato HTTP del modelo de dominio {@code Profesor}.
 */
public record ProfesorDto(String dni, String nombre, boolean disponible, String tematica) {
}

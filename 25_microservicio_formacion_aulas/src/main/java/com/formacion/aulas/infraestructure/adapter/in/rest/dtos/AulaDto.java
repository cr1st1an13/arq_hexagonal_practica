package com.formacion.aulas.infraestructure.adapter.in.rest.dtos;

/**
 * DTO de entrada/salida del adaptador REST.
 * Desacopla el contrato HTTP del modelo de dominio {@code Aula}.
 */
public record AulaDto(int idAula, int capacidad, boolean ocupada) {
}

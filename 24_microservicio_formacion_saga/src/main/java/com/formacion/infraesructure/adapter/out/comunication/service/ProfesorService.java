package com.formacion.infraesructure.adapter.out.comunication.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import com.formacion.application.communication.port.out.ProfesorPort;
import com.formacion.infraesructure.adapter.out.comunication.clienthttp.ProfesorClient;
import com.formacion.infraesructure.adapter.out.comunication.dtos.ProfesorDto;

@Service
public class ProfesorService implements ProfesorPort {
	ProfesorClient profesorClient;

	public ProfesorService(ProfesorClient profesorClient) {
		this.profesorClient = profesorClient;
	}

	/**
	 * Reserva un profesor disponible cuya temática contenga el texto indicado y devuelve su dni.
	 * Optional vacío si el microservicio de profesores responde 409 (ninguno disponible).
	 * Un 400 (temática vacía) no se captura: es un error del llamante, no de disponibilidad.
	 */
	public Optional<String> reservarProfesor(String tematica) {
		try {
			return Optional.ofNullable(profesorClient.reservarProfesor(tematica))
					.map(ProfesorDto::dni);
		} catch (HttpClientErrorException.Conflict e) {
			return Optional.empty();
		}
	}

	/**
	 * Anula la reserva de un profesor (acción de compensación de la saga).
	 * false si el microservicio de profesores responde 404 (no existe o no estaba reservado).
	 */
	public boolean anularReserva(String dni) {
		try {
			profesorClient.anularReserva(dni);
			return true;
		} catch (HttpClientErrorException.NotFound e) {
			return false;
		}
	}
}

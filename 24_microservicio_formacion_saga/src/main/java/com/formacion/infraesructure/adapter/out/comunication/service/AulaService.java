package com.formacion.infraesructure.adapter.out.comunication.service;

import java.util.Optional;

import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;

import com.formacion.application.communication.port.out.AulaPort;
import com.formacion.infraesructure.adapter.out.comunication.clienthttp.AulaClient;
import com.formacion.infraesructure.adapter.out.comunication.dtos.AulaDto;

@Service
public class AulaService implements AulaPort {
	AulaClient aulaClient;

	public AulaService(AulaClient aulaClient) {
		this.aulaClient = aulaClient;
	}

	/**
	 * Reserva un aula libre con al menos la capacidad indicada y devuelve su id.
	 * Optional vacío si el microservicio de aulas responde 409 (ninguna disponible).
	 */
	public Optional<Integer> reservarAula(int capacidad) {
		try {
			return Optional.ofNullable(aulaClient.reservarAula(capacidad))
					.map(AulaDto::idAula);
		} catch (HttpClientErrorException.Conflict e) {
			return Optional.empty();
		}
	}

	/**
	 * Anula la reserva de un aula (acción de compensación de la saga).
	 * false si el microservicio de aulas responde 404 (no existe o no estaba reservada).
	 */
	public boolean anularReserva(int idAula) {
		try {
			aulaClient.anularReserva(idAula);
			return true;
		} catch (HttpClientErrorException.NotFound e) {
			return false;
		}
	}
}

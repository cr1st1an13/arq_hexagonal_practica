package com.formacion.application.service;

import java.lang.System.Logger;
import java.lang.System.Logger.Level;
import java.util.Optional;

import com.formacion.application.communication.port.out.AulaPort;
import com.formacion.application.communication.port.out.ProfesorPort;
import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.domain.model.Curso;
import com.formacion.domain.repository.CursoRepository;

import io.micrometer.observation.annotation.Observed;

public class CursoService implements CursoUseCase {
	private static final Logger LOGGER = System.getLogger(CursoService.class.getName());

	CursoRepository cursoRepository;
	AulaPort aulaPort;
	ProfesorPort profesorPort;
	
	public CursoService(CursoRepository cursoRepository, AulaPort aulaPort, ProfesorPort profesorPort) {
		super();
		this.cursoRepository = cursoRepository;
		this.aulaPort = aulaPort;
		this.profesorPort = profesorPort;
	}

	@Override
	public Long alta(Curso curso) {
		if (cursoRepository.buscarPorId(curso.getId())!=null) {
            throw new IllegalArgumentException(
                    "Ya existe un curso con ese id");
        }
		Integer idAula = aulaPort.reservarAula(curso.getPlazasDisponibles())
				.orElseThrow(() -> new IllegalArgumentException(
						"No hay aulas disponibles para el curso"));

		Optional<String> dni = profesorPort.reservarProfesor(curso.getNombre());
		if (dni.isEmpty()) {
			// Compensación de la saga: se libera el aula reservada en el paso anterior
			IllegalArgumentException error = new IllegalArgumentException(
					"No hay profesores disponibles para el curso");
			anularReservaAula(idAula, error);
			throw error;
		}

		try {
			cursoRepository.guardar(curso);
		} catch (RuntimeException e) {
			// Compensación de la saga: se liberan el aula y el profesor reservados
			anularReservaAula(idAula, e);
			anularReservaProfesor(dni.get(), e);
			throw e;
		}

        return curso.getId();
	}

	/**
	 * Compensación: anula la reserva del aula sin ocultar el error original.
	 * Si la anulación falla, se registra y se adjunta como suprimida al error original.
	 */
	private void anularReservaAula(int idAula, Exception errorOriginal) {
		try {
			if (!aulaPort.anularReserva(idAula)) {
				LOGGER.log(Level.WARNING,
						"No se pudo anular la reserva del aula {0}: no existe o no estaba reservada", idAula);
			}
		} catch (RuntimeException e) {
			LOGGER.log(Level.ERROR,
					"Error al anular la reserva del aula " + idAula + ": queda reservada, requiere revisión manual", e);
			errorOriginal.addSuppressed(e);
		}
	}

	/**
	 * Compensación: anula la reserva del profesor sin ocultar el error original.
	 * Si la anulación falla, se registra y se adjunta como suprimida al error original.
	 */
	private void anularReservaProfesor(String dni, Exception errorOriginal) {
		try {
			if (!profesorPort.anularReserva(dni)) {
				LOGGER.log(Level.WARNING,
						"No se pudo anular la reserva del profesor {0}: no existe o no estaba reservado", dni);
			}
		} catch (RuntimeException e) {
			LOGGER.log(Level.ERROR,
					"Error al anular la reserva del profesor " + dni + ": queda reservado, requiere revisión manual", e);
			errorOriginal.addSuppressed(e);
		}
	}
	@Observed(name = "cursos.buscar")
	@Override
	public Optional<Curso> buscar(Long id) {
		return Optional.of(cursoRepository.buscarPorId(id));
	}

}

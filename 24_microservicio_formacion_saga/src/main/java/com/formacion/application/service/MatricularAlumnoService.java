package com.formacion.application.service;

import com.formacion.application.event.handler.LogReservaObserver;
import com.formacion.application.event.integration.NotificationReservaIntegrationEvent;
import com.formacion.application.event.integration.ReservaIntegrationEvent;
import com.formacion.application.usecase.in.MatricularAlumnoUseCase;
import com.formacion.domain.model.Alumno;
import com.formacion.domain.model.Curso;
import com.formacion.domain.model.Matricula;
import com.formacion.domain.repository.AlumnoRepository;
import com.formacion.domain.repository.CursoRepository;
import com.formacion.domain.repository.MatriculaRepository;
import com.formacion.domain.service.MatriculacionService;

public class MatricularAlumnoService implements MatricularAlumnoUseCase {

    private final AlumnoRepository alumnoRepository;
    private final CursoRepository cursoRepository;
    private final MatriculaRepository matriculaRepository;
    private final MatriculacionService matriculacionService;
    private final NotificationReservaIntegrationEvent notificador;
    public MatricularAlumnoService(
            AlumnoRepository alumnoRepository,
            CursoRepository cursoRepository,
            MatriculaRepository matriculaRepository,
            NotificationReservaIntegrationEvent notificador) {

        this.alumnoRepository = alumnoRepository;
        this.cursoRepository = cursoRepository;
        this.matriculaRepository = matriculaRepository;
        this.matriculacionService = new MatriculacionService(matriculaRepository);
        this.notificador=notificador;
    }

    @Override
	public void matricular(Long matriculaId,Long alumnoId,Long cursoId) {

        // 1. Recuperar los agregados necesarios
        Alumno alumno = alumnoRepository.buscarPorId(alumnoId);
        Curso curso = cursoRepository.buscarPorId(cursoId);
        //registro de observador de evento en curso
        curso.registrarObserver(new LogReservaObserver());
        //notificamos evento integración
        notificador.handle(new ReservaIntegrationEvent(curso.getNombre(), curso.getPlazasDisponibles()));
        // 2. Aplicar las reglas de negocio
        matriculacionService.validarYReservar(alumno, curso);

        // 3. Crear la matrícula
        Matricula matricula = new Matricula(
            matriculaId,
            alumno.getId(),
            curso.getId(),
            curso.getPrecio()
        );

        // 4. Guardar los cambios
        cursoRepository.guardar(curso);
        matriculaRepository.guardar(matricula);
    }
    @Override
	public void confirmar(Long matriculaId) {

        Matricula matricula =
            matriculaRepository.buscarPorId(matriculaId);

        matricula.confirmar();

        matriculaRepository.guardar(matricula);
    }
    @Override
	public void cancelar(Long matriculaId) {

        Matricula matricula =
            matriculaRepository.buscarPorId(matriculaId);

        Curso curso =
            cursoRepository.buscarPorId(matricula.getCursoId());

        matriculacionService.cancelar(matricula, curso);

        matriculaRepository.guardar(matricula);
        cursoRepository.guardar(curso);
    }

	

}

package com.formacion.domain.repository;

import com.formacion.domain.model.Matricula;

public interface MatriculaRepository {
	Matricula buscarPorId(Long id);
	void guardar(Matricula matricula);
	boolean existeMatriculaActiva(Long alumnoId, Long cursoId);
}

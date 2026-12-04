package com.formacion.domain.repository;

import com.formacion.domain.model.Alumno;

public interface AlumnoRepository {
	Alumno buscarPorId(Long id);
	void guardar(Alumno alumno);
}

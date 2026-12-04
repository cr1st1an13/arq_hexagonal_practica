package com.formacion.application.usecase.in;

public interface MatricularAlumnoUseCase {
	void matricular(Long matriculaId, Long alumnoId, Long cursoId);

	void confirmar(Long matriculaId);

	void cancelar(Long matriculaId);
}

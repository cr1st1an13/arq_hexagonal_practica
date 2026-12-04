package com.formacion.infraesructure.adapter.in.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.formacion.application.usecase.in.MatricularAlumnoUseCase;
import com.formacion.infraesructure.adapter.in.rest.dtos.MatriculaRequestDto;

@RestController
@RequestMapping("matriculas")
public class MatriculaController {
	MatricularAlumnoUseCase matricular;

	public MatriculaController(MatricularAlumnoUseCase matricular) {
		super();
		this.matricular = matricular;
	}
	@PostMapping()
	public ResponseEntity<Long> matricular(@RequestBody MatriculaRequestDto matricula){
		matricular.matricular(matricula.id(), matricula.idAlumno(), matricula.idCurso());
		return ResponseEntity.status(HttpStatus.CREATED).body(matricula.id());
	}
}
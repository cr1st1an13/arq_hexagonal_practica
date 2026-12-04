package com.formacion.infraesructure.adapter.in.rest.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.formacion.application.usecase.in.AlumnoUseCase;
import com.formacion.infraesructure.adapter.in.rest.dtos.AlumnoDto;

@RestController
@RequestMapping("alumnos")
public class AlumnoController {
	private final AlumnoUseCase alumno;
    

    public AlumnoController(AlumnoUseCase alumno) {

        this.alumno=alumno;
    }

    @PostMapping
    public ResponseEntity<Long> alta(
            @RequestBody AlumnoDto request) {

        Long id = alumno.alta(request.id(),
                request.nombre(),
                request.email(),
                request.habilitado()
        );

        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }
    @GetMapping("/{id}")
    public ResponseEntity<AlumnoDto> buscar(
            @PathVariable Long id) {

        return alumno.buscar(id)
                .map(alumno -> new AlumnoDto(
                        alumno.getId(),
                        alumno.getNombre(),
                        alumno.getEmail().valor(),
                        alumno.estaHabilitado())
                )
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }	
}

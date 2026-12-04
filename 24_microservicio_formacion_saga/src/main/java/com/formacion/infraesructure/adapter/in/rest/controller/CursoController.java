package com.formacion.infraesructure.adapter.in.rest.controller;

import java.math.BigDecimal;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.domain.model.Curso;
import com.formacion.domain.model.Dinero;
import com.formacion.infraesructure.adapter.in.rest.dtos.CursoDto;

import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;



@RequestMapping("cursos")
@RestController
public class CursoController {
	CursoUseCase curso;
	final Counter counter;
	final Timer timer;
	public CursoController(CursoUseCase curso,MeterRegistry registro) {
		super();
		this.curso = curso;
		counter=Counter.builder("consulta.curso")
				.description("Numero de consultas de cursos")
				.register(registro);
		timer=Timer.builder("tiempo.consulta.curso")
				.description("Tiempo de consulta de cursos")
				.register(registro);
	}
	@PostMapping
    public ResponseEntity<Long> alta(
            @RequestBody CursoDto request) {

        Long id = curso.alta(new Curso(request.id(),
                request.nombre(),
                new Dinero(new BigDecimal(request.precio()),"euros"),
                request.plazasDisponibles()
        ));

        return ResponseEntity.status(HttpStatus.CREATED).body(id);
    }
    @GetMapping("/{id}")
    public ResponseEntity<CursoDto> buscar(
            @PathVariable Long id) {
    	counter.increment();
    	
        return timer.record(()-> curso.buscar(id)
                .map(cur -> new CursoDto(
                        cur.getId(),
                        cur.getNombre(),
                        cur.getPrecio().cantidad().doubleValue(),
                        cur.getPlazasDisponibles())
                )
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build()));
        
                
    }
}

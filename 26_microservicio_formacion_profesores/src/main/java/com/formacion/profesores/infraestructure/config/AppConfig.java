package com.formacion.profesores.infraestructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.formacion.profesores.application.service.ProfesorService;
import com.formacion.profesores.application.usecase.ProfesorUseCase;
import com.formacion.profesores.domain.repository.ProfesorRepository;

@Configuration
public class AppConfig {

    @Bean
    public ProfesorUseCase profesorUseCase(ProfesorRepository profesorRepository) {
        return new ProfesorService(profesorRepository);
    }

}

package com.formacion.infraesructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import com.formacion.application.service.AlumnoService;
import com.formacion.application.service.CursoService;
import com.formacion.application.service.MatricularAlumnoService;
import com.formacion.application.usecase.in.AlumnoUseCase;
import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.application.usecase.in.MatricularAlumnoUseCase;
import com.formacion.domain.repository.AlumnoRepository;
import com.formacion.domain.repository.CursoRepository;
import com.formacion.domain.repository.MatriculaRepository;
import com.formacion.infraesructure.adapter.out.comunication.clienthttp.FormacionClient;
import com.formacion.infraesructure.adapter.out.messaging.kafka.NotificadorReservaKafka;

@Configuration
public class AppConfig {
	NotificadorReservaKafka notificador;
	
	
	public AppConfig(NotificadorReservaKafka notificador) {
		this.notificador = notificador;
	}
	@Bean
	public AlumnoUseCase alumnosService(AlumnoRepository alumnoRepository) {
		return new AlumnoService(alumnoRepository);
	}
	@Bean
	public CursoUseCase cursosService(CursoRepository cursoRepository) {
		return new CursoService(cursoRepository);
	}
	@Bean
	public MatricularAlumnoUseCase matriculasService(AlumnoRepository alumnoRepository,CursoRepository cursoRepository,MatriculaRepository matriculaRepository) {
		return new MatricularAlumnoService(alumnoRepository, cursoRepository, matriculaRepository,notificador);
	}
	/*
	@Bean
	public RestClient getClient() {
		return RestClient.create();
	}*/
	@Bean
    RestClient restClient() {
        return RestClient.create("http://localhost:9000");
    }
    @Bean
    FormacionClient librosClient(RestClient restClient) {
        HttpServiceProxyFactory factory =
            HttpServiceProxyFactory
                .builderFor(
                    RestClientAdapter.create(restClient))
                .build();

        return factory.createClient(FormacionClient.class);
    }

}
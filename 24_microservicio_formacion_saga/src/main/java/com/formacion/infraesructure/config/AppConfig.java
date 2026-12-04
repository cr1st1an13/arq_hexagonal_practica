package com.formacion.infraesructure.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.support.RestClientAdapter;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;

import com.formacion.application.communication.port.out.AulaPort;
import com.formacion.application.communication.port.out.ProfesorPort;
import com.formacion.application.service.AlumnoService;
import com.formacion.application.service.CursoService;
import com.formacion.application.service.MatricularAlumnoService;
import com.formacion.application.usecase.in.AlumnoUseCase;
import com.formacion.application.usecase.in.CursoUseCase;
import com.formacion.application.usecase.in.MatricularAlumnoUseCase;
import com.formacion.domain.repository.AlumnoRepository;
import com.formacion.domain.repository.CursoRepository;
import com.formacion.domain.repository.MatriculaRepository;
import com.formacion.infraesructure.adapter.out.comunication.clienthttp.AulaClient;
import com.formacion.infraesructure.adapter.out.comunication.clienthttp.FormacionClient;
import com.formacion.infraesructure.adapter.out.comunication.clienthttp.ProfesorClient;
import com.formacion.infraesructure.adapter.out.messaging.kafka.NotificadorReservaKafka;

@Configuration
public class AppConfig {
	NotificadorReservaKafka notificador;
	AulaPort aulaPort;
    ProfesorPort profesorPort;
	
	public AppConfig(NotificadorReservaKafka notificador, AulaPort aulaPort, ProfesorPort profesorPort) {
		this.notificador = notificador;
		this.aulaPort = aulaPort;
		this.profesorPort = profesorPort;
	}
	@Bean
	public AlumnoUseCase alumnosService(AlumnoRepository alumnoRepository) {
		return new AlumnoService(alumnoRepository);
	}
	@Bean
	public CursoUseCase cursosService(CursoRepository cursoRepository) {
		return new CursoService(cursoRepository, aulaPort, profesorPort);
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
    @Bean
    AulaClient aulaClient() {
        // RestClient propio (no bean) para no chocar con el RestClient de formacion (puerto 9000)
        RestClient aulasRestClient = RestClient.create("http://localhost:9025");
        HttpServiceProxyFactory factory =
            HttpServiceProxyFactory
                .builderFor(
                    RestClientAdapter.create(aulasRestClient))
                .build();

        return factory.createClient(AulaClient.class);
    }
    @Bean
    ProfesorClient profesorClient() {
        // RestClient propio (no bean) para el microservicio de profesores (puerto 9026)
        RestClient profesoresRestClient = RestClient.create("http://localhost:9026");
        HttpServiceProxyFactory factory =
            HttpServiceProxyFactory
                .builderFor(
                    RestClientAdapter.create(profesoresRestClient))
                .build();

        return factory.createClient(ProfesorClient.class);
    }

}
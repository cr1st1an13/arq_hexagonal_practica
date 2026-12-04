package main.java.com.formacion.profesores.infraestructure.config;

@Configuration
public class AppConfig {

    @Bean
    public ProfesorUseCase profesorUseCase(ProfesorRepository profesorRepository) {
        return new ProfesorService(profesorRepository);
    }

}

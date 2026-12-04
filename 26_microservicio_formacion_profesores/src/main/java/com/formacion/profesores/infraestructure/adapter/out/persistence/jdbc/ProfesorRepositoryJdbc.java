package com.formacion.profesores.infraestructure.adapter.out.persistence.jdbc;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.formacion.profesores.domain.model.Profesor;
import com.formacion.profesores.domain.repository.ProfesorRepository;

/**
 * Adaptador de salida: implementa el puerto ProfesorRepository con JDBC.
 * Tabla esperada: profesores (dni VARCHAR PK, nombre VARCHAR, disponible BOOLEAN, tematica VARCHAR)
 */
@Repository
public class ProfesorRepositoryJdbc implements ProfesorRepository {

    private final JdbcTemplate template;

    private final RowMapper<Profesor> profesorRowMapper = (r, f) -> new Profesor(
            r.getString("dni"),
            r.getString("nombre"),
            r.getBoolean("disponible"),
            r.getString("tematica"));

    public ProfesorRepositoryJdbc(JdbcTemplate template) {
        this.template = template;
    }

    @Override
    public Optional<Profesor> buscarPorDni(String dni) {
        String sql = "select * from profesores where dni=?";
        List<Profesor> profesores = template.query(sql, profesorRowMapper, dni);
        return profesores.stream().findFirst();
    }

    @Override
    public void guardar(Profesor profesor) {
        if (buscarPorDni(profesor.getDni()).isPresent()) {
            template.update("update profesores set nombre=?, disponible=?, tematica=? where dni=?",
                    profesor.getNombre(),
                    profesor.isDisponible(),
                    profesor.getTematica(),
                    profesor.getDni());
            return;
        }
        template.update("insert into profesores (dni, nombre, disponible, tematica) values (?,?,?,?)",
                profesor.getDni(),
                profesor.getNombre(),
                profesor.isDisponible(),
                profesor.getTematica());
    }

    /**
     * Reserva un profesor disponible cuya temática contenga el texto recibido
     * (sin distinguir mayúsculas). Los comodines % y _ que lleguen en el texto
     * se escapan para que se busquen literalmente.
     * El update solo marca al profesor si sigue disponible, así dos peticiones
     * simultáneas no pueden reservar al mismo: si otra lo ha cogido antes,
     * se prueba con el siguiente candidato.
     */
    @Override
    public Optional<Profesor> reservarProfesorDisponible(String tematica) {
        String sql = "select * from profesores where disponible=true "
                + "and lower(tematica) like lower(?) escape '!' order by dni";
        List<Profesor> candidatos = template.query(sql, profesorRowMapper,
                "%" + escaparLike(tematica) + "%");

        for (Profesor profesor : candidatos) {
            int filas = template.update(
                    "update profesores set disponible=false where dni=? and disponible=true",
                    profesor.getDni());
            if (filas == 1) {
                profesor.setDisponible(false);
                return Optional.of(profesor);
            }
        }
        return Optional.empty();
    }

    /**
     * Anula la reserva y deja al profesor disponible.
     * Devuelve false si no existe o no estaba reservado.
     */
    @Override
    public boolean anularReserva(String dni) {
        int filas = template.update(
                "update profesores set disponible=true where dni=? and disponible=false",
                dni);
        return filas == 1;
    }

    private String escaparLike(String texto) {
        return texto.replace("!", "!!").replace("%", "!%").replace("_", "!_");
    }
}

package com.formacion.aulas.infraestructure.adapter.out.persistence.jdbc;

import java.util.List;
import java.util.Optional;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.formacion.aulas.domain.model.Aula;
import com.formacion.aulas.domain.repository.AulaRepository;


@Repository
public class AulaRepositoryJdbc implements AulaRepository {

    private final JdbcTemplate template;

    private final RowMapper<Aula> aulaRowMapper = (r, f) -> new Aula(
            r.getInt("idAula"),
            r.getInt("capacidad"),
            r.getBoolean("ocupada"));

    public AulaRepositoryJdbc(JdbcTemplate template) {
        this.template = template;
    }

    @Override
    public Optional<Aula> buscarPorId(int idAula) {
        String sql = "select * from aulas where idAula=?";
        List<Aula> aulas = template.query(sql, aulaRowMapper, idAula);
        return aulas.stream().findFirst();
    }

    @Override
    public void guardar(Aula aula) {
        if (buscarPorId(aula.getIdAula()).isPresent()) {
            template.update("update aulas set capacidad=?, ocupada=? where idAula=?",
                    aula.getCapacidad(),
                    aula.isOcupada(),
                    aula.getIdAula());
            return;
        }
        template.update("insert into aulas (idAula, capacidad, ocupada) values (?,?,?)",
                aula.getIdAula(),
                aula.getCapacidad(),
                aula.isOcupada());
    }

    @Override
    public Optional<Aula> reservarAulaDisponible(int capacidad) {
        String sql = "select * from aulas where ocupada=false and capacidad>=? order by capacidad asc";
        List<Aula> candidatas = template.query(sql, aulaRowMapper, capacidad);

        for (Aula aula : candidatas) {
            int filas = template.update(
                    "update aulas set ocupada=true where idAula=? and ocupada=false",
                    aula.getIdAula());
            if (filas == 1) {
                aula.setOcupada(true);
                return Optional.of(aula);
            }
        }
        return Optional.empty();
    }

    @Override
    public boolean anularReserva(int idAula) {
        int filas = template.update(
                "update aulas set ocupada=false where idAula=? and ocupada=true",
                idAula);
        return filas == 1;
    }
}

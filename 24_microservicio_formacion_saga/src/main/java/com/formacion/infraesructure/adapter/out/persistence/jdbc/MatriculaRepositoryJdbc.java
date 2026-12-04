package com.formacion.infraesructure.adapter.out.persistence.jdbc;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.formacion.domain.model.Dinero;
import com.formacion.domain.model.EstadoMatricula;
import com.formacion.domain.model.Matricula;
import com.formacion.domain.repository.MatriculaRepository;
@Repository
public class MatriculaRepositoryJdbc implements MatriculaRepository {

	JdbcTemplate template;
    
    public MatriculaRepositoryJdbc(JdbcTemplate template) {
		this.template = template;
	}

	@Override
	public Matricula buscarPorId(Long id) {
		String sql="select * from matriculas where id=?";
		List<Matricula> matriculas=template.query(sql, (r,f)->new Matricula(r.getLong("id"),
				r.getLong("alumnoId"),
				r.getLong("cursoId"),
				new Dinero(new BigDecimal(r.getDouble("precio")),"euros"),
				EstadoMatricula.valueOf(r.getString("estado")))
				,id);
		

        if (matriculas.size()==0) {
            return null;
        }

        
        return matriculas.get(0);
	}

	@Override
	public boolean existeMatriculaActiva(
			Long alumnoId,
			Long cursoId) {
		String sql="select * from matriculas where alumnoId=? and cursoId=? and estado=?";
		List<Matricula> matriculas=template.query(sql, (r,f)->new Matricula(r.getLong("id"),
				r.getLong("alumnoId"),
				r.getLong("cursoId"),
				new Dinero(new BigDecimal(r.getDouble("precio")),"euros"),
				EstadoMatricula.valueOf(r.getString("estado")))
				,alumnoId,cursoId,"CANCELADA");
		return matriculas.size()>0;
	}

	@Override
	public void guardar(Matricula matricula) {
		if(buscarPorId(matricula.getId())!=null) {
			template.update("update matriculas set alumnoId=?,cursoId=?,importe=?,estado=? where id=?", 					
					matricula.getAlumnoId(),
					matricula.getCursoId(),
					matricula.getImporte().cantidad(),
					matricula.getEstado().name(),
					matricula.getId());
		}
		template.update("insert into matriculas (id,alumnoId,cursoId,importe,estado) values(?,?,?,?,?)", 
				matricula.getId(),
				matricula.getAlumnoId(),
				matricula.getCursoId(),
				matricula.getImporte().cantidad(),
				matricula.getEstado().name());
	}

}

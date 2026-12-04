package com.formacion.infraesructure.adapter.out.persistence.jdbc;

import java.math.BigDecimal;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.formacion.domain.model.Curso;
import com.formacion.domain.model.Dinero;
import com.formacion.domain.repository.CursoRepository;
@Repository
public class CursoRepositoryJdbc implements CursoRepository {
	JdbcTemplate template;
    
    public CursoRepositoryJdbc(JdbcTemplate template) {
		this.template = template;
	}

    @Override
    public Curso buscarPorId(Long id) {
    	String sql="select * from cursos where id=?";
		List<Curso> cursos=template.query(sql, (r,f)->new Curso(r.getLong("id"),
				r.getString("nombre"),
				new Dinero(new BigDecimal(r.getDouble("precio")),"euros"),
				r.getInt("plazasDisponibles")),id);
		

        if (cursos.size()==0) {
            return null;
        }

        

        return cursos.get(0);
    }

    @Override
    public void guardar(Curso curso) {
    	if(buscarPorId(curso.getId())!=null) {
    		template.update("update cursos set nombre=?,precio=?,plazasDisponibles=? where id=?",     			
        			curso.getNombre(),
        			curso.getPrecio().cantidad(),
        			curso.getPlazasDisponibles(),
        			curso.getId());
    		return;
    	}
    	template.update("insert into cursos (id,nombre,precio,plazasDisponibles) values(?,?,?,?)", 
    			curso.getId(),
    			curso.getNombre(),
    			curso.getPrecio().cantidad(),
    			curso.getPlazasDisponibles());
    }

}

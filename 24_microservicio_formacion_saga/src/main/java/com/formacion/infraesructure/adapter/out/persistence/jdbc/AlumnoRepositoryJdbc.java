package com.formacion.infraesructure.adapter.out.persistence.jdbc;

import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.formacion.domain.model.Alumno;
import com.formacion.domain.model.Email;
import com.formacion.domain.repository.AlumnoRepository;
@Repository
public class AlumnoRepositoryJdbc implements AlumnoRepository {

    JdbcTemplate template;
    
    public AlumnoRepositoryJdbc(JdbcTemplate template) {
		super();
		this.template = template;
	}

	@Override
    public Alumno buscarPorId(Long id) {
		String sql="select * from alumnos where id=?";
		List<Alumno> alumnos=template.query(sql, (r,f)->new Alumno(r.getLong("id"),
				r.getString("nombre"),
				new Email(r.getString("email")),
				r.getBoolean("habilitado")),id);
		

        if (alumnos.size()==0) {
            return null;
        }

        return alumnos.get(0);
    }

    @Override
    public void guardar(Alumno alumno) {
    	if(buscarPorId(alumno.getId())!=null) {
    		template.update("update alumnos set nombre=?,email=?,habilitado=? where id=?",     			
    				alumno.getNombre(),
    				alumno.getEmail(),
    				alumno.estaHabilitado(),
    				alumno.getId());
    		return;
    	}
    	template.update("insert into alumnos (id,nombre,email,habilitado) values(?,?,?,?)", 
				alumno.getId(),
				alumno.getNombre(),
				alumno.getEmail().valor(),
				alumno.estaHabilitado());
    }

}

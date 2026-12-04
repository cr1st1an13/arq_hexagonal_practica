package com.formacion.infraesructure.adapter.out.comunication.clienthttp;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import com.formacion.infraesructure.adapter.out.comunication.dtos.ProfesorDto;

/**
 * Cliente HTTP declarativo del microservicio de profesores (26_microservicio_formacion_profesores).
 * Las rutas reflejan las de su ProfesorController (@RequestMapping("/profesores")).
 */
@HttpExchange("/profesores")
public interface ProfesorClient {

	/**
	 * POST /profesores/reservas?tematica={tematica}
	 * Devuelve el profesor reservado. Si no hay ninguno disponible, el servicio responde 409
	 * y RestClient lanza HttpClientErrorException.Conflict; si la temática va vacía responde 400
	 * y lanza HttpClientErrorException.BadRequest.
	 */
	@PostExchange("/reservas")
	ProfesorDto reservarProfesor(@RequestParam("tematica") String tematica);

	/**
	 * DELETE /profesores/reserva/{dni}
	 * 204 si se anuló. Si el profesor no existe o no estaba reservado, el servicio responde 404
	 * y RestClient lanza HttpClientErrorException.NotFound.
	 */
	@DeleteExchange("/reserva/{dni}")
	void anularReserva(@PathVariable("dni") String dni);
}

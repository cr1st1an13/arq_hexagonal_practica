package com.formacion.infraesructure.adapter.out.comunication.clienthttp;

import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

import com.formacion.infraesructure.adapter.out.comunication.dtos.AulaDto;

/**
 * Cliente HTTP declarativo del microservicio de aulas (25_microservicio_formacion_aulas).
 * Las rutas reflejan las de su AulaController (@RequestMapping("/aulas")).
 */
@HttpExchange("/aulas")
public interface AulaClient {

	/**
	 * POST /aulas/reservas?capacidad={capacidad}
	 * Devuelve el aula reservada. Si no hay ninguna libre, el servicio responde 409
	 * y RestClient lanza HttpClientErrorException.Conflict.
	 */
	@PostExchange("/reservas")
	AulaDto reservarAula(@RequestParam("capacidad") int capacidad);

	/**
	 * DELETE /aulas/reserva/{idAula}
	 * 204 si se anuló. Si el aula no existe o no estaba reservada, el servicio responde 404
	 * y RestClient lanza HttpClientErrorException.NotFound.
	 */
	@DeleteExchange("/reserva/{idAula}")
	void anularReserva(@PathVariable("idAula") int idAula);
}

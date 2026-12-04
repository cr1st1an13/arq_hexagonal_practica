package com.formacion.infraesructure.adapter.out.comunication.clienthttp;

import java.util.List;

import org.springframework.web.service.annotation.GetExchange;

import com.formacion.infraesructure.adapter.out.comunication.dtos.FormacionDto;

public interface FormacionClient {
	@GetExchange("formacion")
	List<FormacionDto> catalogo();
}

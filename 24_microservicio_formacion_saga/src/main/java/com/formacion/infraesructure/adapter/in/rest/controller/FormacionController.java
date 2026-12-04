package com.formacion.infraesructure.adapter.in.rest.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.formacion.infraesructure.adapter.out.comunication.dtos.FormacionDto;
import com.formacion.infraesructure.adapter.out.comunication.service.FormacionService;

@RestController
public class FormacionController {
	FormacionService formacionService;

	public FormacionController(FormacionService formacionService) {
		this.formacionService = formacionService;
	}
	@GetMapping("externo")
	public List<FormacionDto> catalogoExterno(){
		return formacionService.listaFormaciones();
	}
}

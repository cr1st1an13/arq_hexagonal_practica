package com.formacion.infraesructure.adapter.out.comunication.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.formacion.infraesructure.adapter.out.comunication.clienthttp.FormacionClient;
import com.formacion.infraesructure.adapter.out.comunication.dtos.FormacionDto;

@Service
public class FormacionService {
	FormacionClient formacionClient;
	
	public FormacionService(FormacionClient formacionClient) {
		this.formacionClient = formacionClient;
	}

	/*RestClient restClient;
	final String URL_EXTERNA="http://localhost:9000/formacion";
	public FormacionService(RestClient restClient) {
		this.restClient = restClient;
	}
	
	public List<FormacionDto> listaFormaciones(){
		return Arrays.asList(
				restClient.get()
				.uri(URL_EXTERNA)
				.retrieve()
				.body(FormacionDto[].class)
				);
	}*/
	public List<FormacionDto> listaFormaciones(){
		return formacionClient.catalogo();
	}
}

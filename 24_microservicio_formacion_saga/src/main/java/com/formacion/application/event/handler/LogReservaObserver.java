package com.formacion.application.event.handler;

import com.formacion.domain.event.ReservaEvent;
import com.formacion.domain.event.ReservaObserver;

public class LogReservaObserver implements ReservaObserver {

	@Override
	public void handle(ReservaEvent event) {
		System.out.println("Reserva en el curso "+event.curso()+" quedan "+event.disponibles());
	}

}

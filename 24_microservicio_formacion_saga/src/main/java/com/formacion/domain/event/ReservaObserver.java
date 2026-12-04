package com.formacion.domain.event;

public interface ReservaObserver {
	void handle(ReservaEvent event);
}

package com.formacion.application.event.integration;

public interface NotificationReservaIntegrationEvent {
	void handle(ReservaIntegrationEvent event);
}

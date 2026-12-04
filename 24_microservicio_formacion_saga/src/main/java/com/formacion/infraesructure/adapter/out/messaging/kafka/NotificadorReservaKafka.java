package com.formacion.infraesructure.adapter.out.messaging.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import com.formacion.application.event.integration.NotificationReservaIntegrationEvent;
import com.formacion.application.event.integration.ReservaIntegrationEvent;

@Component
public class NotificadorReservaKafka implements NotificationReservaIntegrationEvent {
	KafkaTemplate<String, ReservaIntegrationEvent> template;
	final String TOPIC_NAME="reservaTopic";
	public NotificadorReservaKafka(KafkaTemplate<String, ReservaIntegrationEvent> template) {
		this.template = template;
	}

	@Override
	public void handle(ReservaIntegrationEvent event) {
		template.send(TOPIC_NAME, event);
	}

}

package com.formacion.application.communication.port.out;

import java.util.Optional;

public interface AulaPort {
    Optional<Integer> reservarAula(int capacidad);
    boolean anularReserva(int idAula);
}

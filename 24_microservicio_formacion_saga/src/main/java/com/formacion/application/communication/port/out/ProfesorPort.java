package com.formacion.application.communication.port.out;

import java.util.Optional;

public interface ProfesorPort {
    Optional<String> reservarProfesor(String tematica);
    boolean anularReserva(String dni);
}

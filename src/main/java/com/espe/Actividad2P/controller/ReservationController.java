package com.espe.Actividad2P.controller;

import com.espe.Actividad2P.model.ReservationEvent;
import com.espe.Actividad2P.util.ReservationFilters;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

import java.util.List;

@RestController
public class ReservationController {

    @GetMapping("/api/reservations/stream")
    public Flux<ReservationEvent> streamReservations() {

        ReservationEvent r1 = new ReservationEvent("R1", "Juan Pérez", 350.0, List.of("juan@gmail.com"));
        ReservationEvent r2 = new ReservationEvent("R2", "Ana Torres", -100.0, List.of("ana@gmail.com"));
        ReservationEvent r3 = new ReservationEvent("R3", "Carlos Ruiz", 600.0, List.of("carlos@gmail.com"));
        ReservationEvent r4 = new ReservationEvent("R4", "María López", 250.0, List.of());
        ReservationEvent r5 = new ReservationEvent("R5", "Pedro Gómez", 800.0, List.of("pedro@gmail.com"));
        ReservationEvent defaultReservation = new ReservationEvent("DEFAULT", "Reserva por defecto", 0.0, List.of("default@gmail.com"));
        return Flux.just(r1, r2, r3, r4, r5)
                .filter(ReservationFilters.validacion)
                .doOnNext(ReservationFilters.imprimir)
                .defaultIfEmpty(defaultReservation);
    }

}
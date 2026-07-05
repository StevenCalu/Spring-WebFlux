package com.espe.Actividad2P.util;

import com.espe.Actividad2P.model.ReservationEvent;

import java.util.function.Consumer;
import java.util.function.Predicate;

public class ReservationFilters {

    public static Predicate<ReservationEvent> validacion =
            reservation -> reservation.getPrice() > 0
                    && !reservation.getEmails().isEmpty();

    public static Consumer<ReservationEvent> imprimir =
            reservation -> System.out.println("Procesando reserva: " + reservation.getId() + " - " + reservation.getPassengerName()
            );

}
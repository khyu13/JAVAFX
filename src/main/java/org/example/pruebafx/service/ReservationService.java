package org.example.pruebafx.service;

import org.example.pruebafx.dao.ReservationDAO;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.model.User;

import java.time.LocalDate;

public class ReservationService {

    private final ReservationDAO reservationDAO = new ReservationDAO();

    public Reservation makeReservation(User user,
                                       Court court,
                                       LocalDate date,
                                       String timeSlot) {

        if (user == null)
            throw new IllegalArgumentException("Debes iniciar sesión");

        if (court == null)
            throw new IllegalArgumentException("Pista inválida");

        Reservation reservation =
                new Reservation(user, court, date, timeSlot);

        reservationDAO.save(reservation);

        return reservation;
    }

    public void updateReservation(Reservation reservation) {

        reservationDAO.update(reservation);
    }

    public void deleteReservation(Reservation reservation) {

        reservationDAO.delete(reservation);
    }
}
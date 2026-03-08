package org.example.pruebafx.service;

import org.example.pruebafx.dao.ReservationDAO;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.model.User;
import org.example.pruebafx.model.ReservationStatus;
import java.util.List;

import java.time.LocalDate;

public class ReservationService {

    private final ReservationDAO reservationDAO = new ReservationDAO();

    public Reservation makeReservation(User user, Court court, LocalDate date, String timeSlot) {

        if (user == null)
            throw new IllegalArgumentException("Debes iniciar sesión");

        if (court == null)
            throw new IllegalArgumentException("Pista inválida");

        if (!court.getStatus().equals("DISPONIBLE")) {
            throw new IllegalArgumentException("La pista no está disponible.");
        }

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

    public List<Reservation> getUserReservations(User user) {
        return reservationDAO.findByUser(user);
    }

    public void cancelReservation(Reservation reservation) {
        reservation.setStatus(ReservationStatus.CANCELADA);
        reservationDAO.update(reservation);
    }

    public void modifyReservation(Reservation reservation, LocalDate newDate, String newTimeSlot) {
        if (newDate.isBefore(LocalDate.now())) {
            throw new IllegalArgumentException("No puedes reservar en una fecha pasada.");
        }
        if (reservationDAO.isTimeSlotTaken(reservation.getCourt(), newDate, newTimeSlot)) {
            throw new IllegalArgumentException("Ese horario ya está ocupado.");
        }
        reservation.setDate(newDate);
        reservation.setTimeSlot(newTimeSlot);
        reservationDAO.update(reservation);
    }
}
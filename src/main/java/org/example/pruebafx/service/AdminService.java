package org.example.pruebafx.service;

import org.example.pruebafx.dao.CourtDAO;
import org.example.pruebafx.dao.ReservationDAO;
import org.example.pruebafx.dao.SportDAO;
import org.example.pruebafx.dao.UserDAO;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.model.Sport;
import org.example.pruebafx.model.User;

import java.util.List;

public class AdminService {

    private final CourtDAO courtDAO = new CourtDAO();
    private final SportDAO sportDAO = new SportDAO();
    private final UserDAO userDAO = new UserDAO();
    private final ReservationDAO reservationDAO = new ReservationDAO();

    // ===== DEPORTES =====
    public Sport addSport(String name) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("El nombre del deporte no puede estar vacío.");
        }
        if (sportDAO.findByName(name) != null) {
            throw new IllegalArgumentException("Ya existe ese deporte.");
        }
        Sport sport = new Sport(name);
        sportDAO.save(sport);
        return sport;
    }

    public void deleteSport(Sport sport) {
        sportDAO.delete(sport);
    }

    public List<Sport> getAllSports() {
        return sportDAO.findAll();
    }

    // ===== PISTAS =====
    public Court addCourt(String name, Sport sport, double price,
                          String address, String status, String imageFile) {
        if (name == null || name.isEmpty()) {
            throw new IllegalArgumentException("El nombre de la pista no puede estar vacío.");
        }
        if (price <= 0) {
            throw new IllegalArgumentException("El precio debe ser mayor que 0.");
        }
        Court court = new Court(name, sport, price, address, status, imageFile);
        courtDAO.save(court);
        return court;
    }

    public void updateCourt(Court court) {
        courtDAO.update(court);
    }

    public void deleteCourt(Court court) {
        courtDAO.deleteWithDependencies(court);
    }

    public List<Court> getAllCourts() {
        return courtDAO.findAll();
    }
}
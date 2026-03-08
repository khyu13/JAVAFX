package org.example.pruebafx.util;

import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.model.Sport;
import org.example.pruebafx.model.User;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class InMemoryStore {

    private static String currentUser = "Usuario";
    private static Court selectedCourt;
    private static User loggedUser;
    private static Reservation reservationToModify;

    // ===== DEPORTES =====
    private static final List<Sport> sportObjects = new ArrayList<>(List.of(
            new Sport("Pádel"), new Sport("Tenis"), new Sport("Fútbol"),
            new Sport("Baloncesto"), new Sport("Balonmano"),
            new Sport("Hockey"), new Sport("Ping Pong")
    ));

    // ===== PISTAS =====
    private static final List<Court> courts = new ArrayList<>(List.of(
            new Court("Pista Pádel 1",      getSportByName("Pádel"),      15, "Avenida de los Europeos", "DISPONIBLE",       "padel1.jpg"),
            new Court("Pista Pádel 2",      getSportByName("Pádel"),      15, "Avenida de los Europeos", "DISPONIBLE",       "padel2.jpg"),
            new Court("Pista Pádel 3",      getSportByName("Pádel"),      18, "Calle Mayor 12",           "EN MANTENIMIENTO", "padel3.jpg"),
            new Court("Pista Pádel 4",      getSportByName("Pádel"),      18, "Calle Mayor 12",           "NO DISPONIBLE",    "padel4.jpg"),
            new Court("Pista Tenis 1",      getSportByName("Tenis"),      20, "Avenida de las Americas",  "DISPONIBLE",       "tenis1.jpg"),
            new Court("Pista Tenis 2",      getSportByName("Tenis"),      20, "Avenida de las Americas",  "DISPONIBLE",       "tenis2.jpg"),
            new Court("Pista Tenis 3",      getSportByName("Tenis"),      22, "Calle Alameda 76",          "EN MANTENIMIENTO", "tenis3.jpg"),
            new Court("Pista Tenis 4",      getSportByName("Tenis"),      22, "Calle Alameda 76",          "NO DISPONIBLE",    "tenis4.jpg"),
            new Court("Campo Fútbol 1",     getSportByName("Fútbol"),     30, "Calle Alameda 76",          "DISPONIBLE",       "futbol1.jpg"),
            new Court("Campo Fútbol 2",     getSportByName("Fútbol"),     30, "Calle Alameda 76",          "DISPONIBLE",       "futbol2.jpg"),
            new Court("Campo Fútbol 3",     getSportByName("Fútbol"),     35, "Avenida del Deporte 5",     "EN MANTENIMIENTO", "futbol3.jpg"),
            new Court("Campo Fútbol 4",     getSportByName("Fútbol"),     35, "Avenida del Deporte 5",     "NO DISPONIBLE",    "futbol4.jpg"),
            new Court("Pista Baloncesto 1", getSportByName("Baloncesto"), 20, "Polideportivo Central",     "DISPONIBLE",       "baloncesto1.jpg"),
            new Court("Pista Baloncesto 2", getSportByName("Baloncesto"), 20, "Polideportivo Central",     "DISPONIBLE",       "baloncesto2.jpg"),
            new Court("Pista Baloncesto 3", getSportByName("Baloncesto"), 22, "Calle Norte 8",             "EN MANTENIMIENTO", "baloncesto3.jpg"),
            new Court("Pista Baloncesto 4", getSportByName("Baloncesto"), 22, "Calle Norte 8",             "NO DISPONIBLE",    "baloncesto4.jpg"),
            new Court("Pista Balonmano 1",  getSportByName("Balonmano"),  18, "Polideportivo Central",     "DISPONIBLE",       "balonmano1.jpg"),
            new Court("Pista Balonmano 2",  getSportByName("Balonmano"),  18, "Polideportivo Central",     "DISPONIBLE",       "balonmano2.jpg"),
            new Court("Pista Balonmano 3",  getSportByName("Balonmano"),  20, "Avenida del Deporte 5",     "EN MANTENIMIENTO", "balonmano3.jpg"),
            new Court("Pista Balonmano 4",  getSportByName("Balonmano"),  20, "Avenida del Deporte 5",     "NO DISPONIBLE",    "balonmano4.jpg"),
            new Court("Pista Hockey 1",     getSportByName("Hockey"),     25, "Calle Sur 15",              "DISPONIBLE",       "hockey1.jpg"),
            new Court("Pista Hockey 2",     getSportByName("Hockey"),     25, "Calle Sur 15",              "DISPONIBLE",       "hockey2.jpg"),
            new Court("Pista Hockey 3",     getSportByName("Hockey"),     28, "Avenida de los Europeos",   "EN MANTENIMIENTO", "hockey3.jpg"),
            new Court("Pista Hockey 4",     getSportByName("Hockey"),     28, "Avenida de los Europeos",   "NO DISPONIBLE",    "hockey4.jpg"),
            new Court("Mesa Ping Pong 1",   getSportByName("Ping Pong"),  10, "Polideportivo Central",     "DISPONIBLE",       "pingpong1.jpg"),
            new Court("Mesa Ping Pong 2",   getSportByName("Ping Pong"),  10, "Polideportivo Central",     "DISPONIBLE",       "pingpong2.jpg"),
            new Court("Mesa Ping Pong 3",   getSportByName("Ping Pong"),  12, "Calle Mayor 12",            "EN MANTENIMIENTO", "pingpong3.jpg"),
            new Court("Mesa Ping Pong 4",   getSportByName("Ping Pong"),  12, "Calle Mayor 12",            "NO DISPONIBLE",    "pingpong4.jpg")
    ));

    // ===== RESERVAS =====
    private static final List<Reservation> reservations = new ArrayList<>();

    // ===== FAVORITOS =====
    private static final List<Court> favorites = new ArrayList<>();

    // ===== HORARIOS =====
    private static final List<String> timeSlots = List.of(
            "09:00", "10:00", "11:00", "12:00",
            "16:00", "17:00", "18:00", "19:00"
    );

    // ===== DEPORTES =====
    public static List<String> getSports() {
        return sportObjects.stream().map(Sport::getName).toList();
    }

    public static List<Sport> getSportObjects() { return sportObjects; }

    public static Sport getSportByName(String name) {
        return sportObjects.stream()
                .filter(s -> s.getName().equals(name))
                .findFirst()
                .orElse(null);
    }

    public static void addSport(String name) {
        if (sportObjects.stream().noneMatch(s -> s.getName().equals(name))) {
            sportObjects.add(new Sport(name));
        }
    }

    public static void removeSport(String name) {
        sportObjects.removeIf(s -> s.getName().equals(name));
    }

    // ===== GETTERS Y SETTERS =====
    public static String getCurrentUser()             { return currentUser; }
    public static void setCurrentUser(String u)       { currentUser = u; }

    public static User getLoggedUser()                { return loggedUser; }
    public static void setLoggedUser(User u)          { loggedUser = u; }

    public static Court getSelectedCourt()            { return selectedCourt; }
    public static void setSelectedCourt(Court c)      { selectedCourt = c; }

    public static Reservation getReservationToModify()       { return reservationToModify; }
    public static void setReservationToModify(Reservation r) { reservationToModify = r; }

    // ===== PISTAS =====
    public static List<Court> getCourts()             { return courts; }
    public static void addCourt(Court c)              { courts.add(c); }
    public static void removeCourt(Court c)           { courts.remove(c); }

    // ===== RESERVAS =====
    public static List<Reservation> getReservations() { return reservations; }
    public static void addReservation(Reservation r)  { reservations.add(r); }
    public static void removeReservation(Reservation r) { reservations.remove(r); }

    // ===== FAVORITOS =====
    public static List<Court> getFavorites()          { return favorites; }

    public static void addFavorite(Court c) {
        if (!isFavorite(c)) favorites.add(c);
    }

    public static void removeFavorite(Court c) {
        favorites.removeIf(f -> f.getId() == c.getId());
    }

    public static boolean isFavorite(Court c) {
        return favorites.stream().anyMatch(f -> f.getId() == c.getId());
    }

    // ===== HORARIOS =====
    public static List<String> getTimeSlots() { return timeSlots; }

    public static boolean isTimeSlotTaken(Court court, LocalDate date, String timeSlot) {
        return reservations.stream().anyMatch(r ->
                r.getCourt().getId() == court.getId() &&
                        r.getDate().equals(date) &&
                        r.getTimeSlot().equals(timeSlot)
        );
    }
}
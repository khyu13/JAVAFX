package org.example.pruebafx.util;

import org.example.pruebafx.model.User;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Reservation;

public class SessionManager {

    private static User loggedUser;
    private static Court selectedCourt;
    private static Reservation reservationToModify;

    public static User getLoggedUser()                       { return loggedUser; }
    public static void setLoggedUser(User u)                 { loggedUser = u; }

    public static String getCurrentUserName() {
        return loggedUser != null ? loggedUser.getName() : "Usuario";
    }

    public static Court getSelectedCourt()                   { return selectedCourt; }
    public static void setSelectedCourt(Court c)             { selectedCourt = c; }

    public static Reservation getReservationToModify()       { return reservationToModify; }
    public static void setReservationToModify(Reservation r) { reservationToModify = r; }

    public static void logout() {
        loggedUser = null;
        selectedCourt = null;
        reservationToModify = null;
    }
}
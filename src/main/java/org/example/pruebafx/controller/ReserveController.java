package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import org.example.pruebafx.dao.ReservationDAO;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.service.ReservationService;
import org.example.pruebafx.util.SceneManager;
import org.example.pruebafx.util.SessionManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class ReserveController implements Initializable {

    @FXML private Label userLabel;
    @FXML private ImageView courtImage;
    @FXML private Label courtName;
    @FXML private Label courtSport;
    @FXML private Label courtPrice;
    @FXML private Label courtAddr;
    @FXML private DatePicker datePicker;
    @FXML private FlowPane timeSlotsContainer;
    @FXML private Label summaryLabel;
    @FXML private Button confirmBtn;

    private Court court;
    private String selectedTime = null;

    private final ReservationService reservationService = new ReservationService();
    private final ReservationDAO reservationDAO = new ReservationDAO();

    private static final List<String> TIME_SLOTS = List.of(
            "09:00", "10:00", "11:00", "12:00",
            "16:00", "17:00", "18:00", "19:00"
    );

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        court = SessionManager.getSelectedCourt();
        userLabel.setText(SessionManager.getCurrentUserName());

        courtName.setText(court.getName());
        courtSport.setText(court.getSport());
        courtPrice.setText(court.getPricePerHour() + "€/h");
        courtAddr.setText(court.getAddress());

        try {
            courtImage.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/pruebafx/images/" + court.getImageFile())));
        } catch (Exception e) { /* sin imagen */ }

        datePicker.setDayCellFactory(picker -> new DateCell() {
            @Override
            public void updateItem(LocalDate date, boolean empty) {
                super.updateItem(date, empty);
                setDisable(empty || date.isBefore(LocalDate.now()));
            }
        });
    }

    @FXML
    private void handleDateSelected() {
        LocalDate date = datePicker.getValue();
        if (date == null) return;

        selectedTime = null;
        confirmBtn.setDisable(true);
        summaryLabel.setText("");
        timeSlotsContainer.getChildren().clear();

        for (String slot : TIME_SLOTS) {
            Button btn = new Button(slot);
            boolean taken = reservationDAO.isTimeSlotTaken(court, date, slot);

            if (taken) {
                btn.getStyleClass().add("slot-taken");
                btn.setDisable(true);
            } else {
                btn.getStyleClass().add("slot-free");
                btn.setOnAction(e -> selectTimeSlot(btn, slot));
            }
            timeSlotsContainer.getChildren().add(btn);
        }
    }

    private void selectTimeSlot(Button btn, String slot) {
        timeSlotsContainer.getChildren().forEach(
                n -> n.getStyleClass().remove("slot-selected"));
        btn.getStyleClass().add("slot-selected");
        selectedTime = slot;
        summaryLabel.setText("Reserva: " + court.getName() +
                " · " + datePicker.getValue() +
                " · " + slot +
                " · " + court.getPricePerHour() + "€");
        confirmBtn.setDisable(false);
    }


    @FXML
    private void handleConfirm() {
        try {
            Reservation reservationToModify = SessionManager.getReservationToModify();

            if (reservationToModify != null) {
                // MODIFICAR reserva existente
                reservationService.modifyReservation(
                        reservationToModify,
                        datePicker.getValue(),
                        selectedTime
                );
                SessionManager.setReservationToModify(null);
                showAlert(Alert.AlertType.INFORMATION, "¡Reserva modificada!",
                        "Tu reserva ha sido actualizada correctamente.");
            } else {
                // NUEVA reserva
                reservationService.makeReservation(
                        SessionManager.getLoggedUser(),
                        court,
                        datePicker.getValue(),
                        selectedTime
                );
                showAlert(Alert.AlertType.INFORMATION, "¡Reserva confirmada!",
                        "Has reservado " + court.getName() +
                                " el " + datePicker.getValue() +
                                " a las " + selectedTime + ".\n" +
                                "Total: " + court.getPricePerHour() + "€");
            }

            SceneManager.navigateTo("dashboard-view.fxml");

        } catch (IllegalArgumentException e) {
            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error");
            alert.setHeaderText(null);
            alert.setContentText(e.getMessage());
            alert.showAndWait();
        }
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML private void handleInicio()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handlePistas()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handleMisReservas() { SceneManager.navigateTo("my-reservations-view.fxml"); }
    @FXML private void handleFavoritos()   { SceneManager.navigateTo("favorites-view.fxml"); }
    @FXML private void handleAjustes()     { SceneManager.navigateTo("settings-view.fxml"); }
}

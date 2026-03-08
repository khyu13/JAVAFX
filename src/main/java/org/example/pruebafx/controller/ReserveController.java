package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.FlowPane;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.dao.CourtDAO;
import org.example.pruebafx.service.ReservationService;
import org.example.pruebafx.util.InMemoryStore;
import org.example.pruebafx.util.SceneManager;

import java.net.URL;
import java.time.LocalDate;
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

    private final CourtDAO courtDAO = new CourtDAO();
    private final ReservationService reservationService = new ReservationService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        court = InMemoryStore.getSelectedCourt();

        userLabel.setText(InMemoryStore.getCurrentUser());

        courtName.setText(court.getName());
        courtSport.setText(court.getSport());
        courtPrice.setText(court.getPricePerHour() + "€/h");
        courtAddr.setText(court.getAddress());

        try {
            courtImage.setImage(new Image(
                    getClass().getResourceAsStream(
                            "/org/example/pruebafx/images/" + court.getImageFile()
                    )
            ));
        } catch (Exception e) { }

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

        for (String slot : InMemoryStore.getTimeSlots()) {

            Button btn = new Button(slot);

            boolean taken = InMemoryStore.isTimeSlotTaken(court, date, slot);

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
                n -> n.getStyleClass().remove("slot-selected")
        );

        btn.getStyleClass().add("slot-selected");

        selectedTime = slot;

        summaryLabel.setText(
                "Reserva: " + court.getName() +
                        " · " + datePicker.getValue() +
                        " · " + slot +
                        " · " + court.getPricePerHour() + "€"
        );

        confirmBtn.setDisable(false);
    }

    @FXML
    private void handleConfirm() {

        try {

            Court courtFromDB = courtDAO.findByName(court.getName());

            if (courtFromDB == null) {

                Alert alert = new Alert(Alert.AlertType.ERROR);
                alert.setTitle("Error");
                alert.setHeaderText(null);
                alert.setContentText("La pista no existe en la BD.");
                alert.showAndWait();
                return;
            }

            Reservation r = reservationService.makeReservation(
                    InMemoryStore.getLoggedUser(),
                    courtFromDB,
                    datePicker.getValue(),
                    selectedTime
            );

            InMemoryStore.addReservation(r);

            Alert alert = new Alert(Alert.AlertType.INFORMATION);
            alert.setTitle("¡Reserva confirmada!");
            alert.setHeaderText(null);
            alert.setContentText(
                    "Has reservado " + courtFromDB.getName() +
                            " el " + datePicker.getValue() +
                            " a las " + selectedTime +
                            "\nTotal: " + courtFromDB.getPricePerHour() + "€"
            );

            alert.showAndWait();

            SceneManager.navigateTo("dashboard-view.fxml");

        } catch (Exception e) {

            Alert alert = new Alert(Alert.AlertType.ERROR);
            alert.setTitle("Error al hacer la reserva");
            alert.setHeaderText(null);
            alert.setContentText("Error: " + e.getMessage());
            alert.showAndWait();

            e.printStackTrace();
        }
    }

    @FXML private void handleInicio()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handlePistas()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handleMisReservas() { SceneManager.navigateTo("my-reservations-view.fxml"); }
    @FXML private void handleFavoritos()   { SceneManager.navigateTo("favorites-view.fxml"); }
    @FXML private void handleAjustes()     { SceneManager.navigateTo("settings-view.fxml"); }
}
package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.service.ReservationService;
import org.example.pruebafx.util.SceneManager;
import org.example.pruebafx.util.SessionManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class MyReservationController implements Initializable {

    @FXML private Label userLabel;
    @FXML private VBox reservationsContainer;
    @FXML private Button btnProximas;
    @FXML private Button btnPasadas;

    private final ReservationService reservationService = new ReservationService();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        userLabel.setText(SessionManager.getCurrentUserName());
        showReservations(true);
    }

    private void showReservations(boolean upcoming) {
        reservationsContainer.getChildren().clear();

        List<Reservation> all = reservationService.getUserReservations(
                SessionManager.getLoggedUser());

        List<Reservation> filtered = all.stream()
                .filter(r -> upcoming
                        ? !r.getDate().isBefore(LocalDate.now())
                        : r.getDate().isBefore(LocalDate.now()))
                .toList();

        if (filtered.isEmpty()) {
            Label empty = new Label(upcoming
                    ? "No tienes reservas próximas"
                    : "No tienes reservas pasadas");
            empty.getStyleClass().add("court-address");
            reservationsContainer.getChildren().add(empty);
            return;
        }

        for (Reservation r : filtered) {
            reservationsContainer.getChildren().add(createReservationRow(r, upcoming));
        }
    }

    private HBox createReservationRow(Reservation r, boolean canModify) {
        HBox row = new HBox(16);
        row.getStyleClass().add("reservation-row");
        row.setAlignment(Pos.CENTER_LEFT);

        ImageView img = new ImageView();
        img.setFitWidth(90);
        img.setFitHeight(60);
        img.setPreserveRatio(false);
        try {
            img.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/pruebafx/images/" + r.getCourt().getImageFile())));
        } catch (Exception e) { /* sin imagen */ }

        VBox info = new VBox(4);
        HBox.setHgrow(info, Priority.ALWAYS);
        Label name = new Label(r.getCourt().getName().toUpperCase());
        name.getStyleClass().add("court-name");
        Label datetime = new Label(r.getDate() + "   " + r.getTimeSlot());
        datetime.getStyleClass().add("court-address");
        Label price = new Label(r.getTotalPrice() + " €");
        price.getStyleClass().add("court-price");
        Label status = new Label(r.getStatus().toString());
        status.getStyleClass().add("badge");
        info.getChildren().addAll(name, datetime, price, status);

        row.getChildren().addAll(img, info);

        if (canModify) {
            VBox buttons = new VBox(8);
            buttons.setAlignment(Pos.CENTER);

            Button modify = new Button("MODIFICAR");
            modify.getStyleClass().add("btn-modify");
            modify.setOnAction(e -> handleModify(r));

            Button cancel = new Button("CANCELAR");
            cancel.getStyleClass().add("btn-cancel");
            cancel.setOnAction(e -> handleCancel(r));

            buttons.getChildren().addAll(modify, cancel);
            row.getChildren().add(buttons);
        }

        return row;
    }

    private void handleModify(Reservation r) {
        SessionManager.setSelectedCourt(r.getCourt());
        SessionManager.setReservationToModify(r);
        SceneManager.navigateTo("reserve-view.fxml");
    }

    private void handleCancel(Reservation r) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Cancelar reserva");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Seguro que quieres cancelar la reserva de " +
                r.getCourt().getName() + " el " + r.getDate() + "?");

        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                reservationService.cancelReservation(r);
                showReservations(true);
            }
        });
    }

    @FXML private void handleProximas() {
        btnProximas.getStyleClass().setAll("tab-btn-active");
        btnPasadas.getStyleClass().setAll("tab-btn");
        showReservations(true);
    }

    @FXML private void handlePasadas() {
        btnPasadas.getStyleClass().setAll("tab-btn-active");
        btnProximas.getStyleClass().setAll("tab-btn");
        showReservations(false);
    }

    @FXML private void handleInicio()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handlePistas()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handleMisReservas() { /* ya estamos aquí */ }
    @FXML private void handleFavoritos()   { SceneManager.navigateTo("favorites-view.fxml"); }
    @FXML private void handleAjustes()     { SceneManager.navigateTo("settings-view.fxml"); }
}
package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;

import org.example.pruebafx.dao.ReservationDAO;
import org.example.pruebafx.model.Reservation;
import org.example.pruebafx.model.User;
import org.example.pruebafx.util.InMemoryStore;
import org.example.pruebafx.util.SceneManager;

import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

public class MyReservationController implements Initializable {

    @FXML private Label userLabel;
    @FXML private VBox reservationsContainer;
    @FXML private Button btnProximas;
    @FXML private Button btnPasadas;

    private final ReservationDAO reservationDAO = new ReservationDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {

        userLabel.setText(InMemoryStore.getCurrentUser());

        showReservations(true);
    }

    private void showReservations(boolean upcoming) {

        reservationsContainer.getChildren().clear();

        User user = InMemoryStore.getLoggedUser();

        List<Reservation> filtered = reservationDAO.findByUser(user)
                .stream()
                .filter(r -> upcoming
                        ? !r.getDate().isBefore(LocalDate.now())
                        : r.getDate().isBefore(LocalDate.now()))
                .toList();

        if (filtered.isEmpty()) {

            Label empty = new Label(
                    upcoming
                            ? "No tienes reservas próximas"
                            : "No tienes reservas pasadas"
            );

            reservationsContainer.getChildren().add(empty);

            return;
        }

        for (Reservation r : filtered) {

            reservationsContainer.getChildren().add(
                    createReservationRow(r, upcoming)
            );
        }
    }

    private HBox createReservationRow(Reservation r, boolean canModify) {

        HBox row = new HBox(16);

        row.setAlignment(Pos.CENTER_LEFT);

        ImageView img = new ImageView();

        img.setFitWidth(90);
        img.setFitHeight(60);

        try {

            img.setImage(new Image(
                    getClass().getResourceAsStream(
                            "/org/example/pruebafx/images/" +
                                    r.getCourt().getImageFile()
                    )
            ));

        } catch (Exception ignored) {}

        VBox info = new VBox(4);

        HBox.setHgrow(info, Priority.ALWAYS);

        Label name = new Label(r.getCourt().getName().toUpperCase());

        Label datetime = new Label(
                r.getDate() + " " +
                        r.getTimeSlot()
        );

        Label price = new Label(r.getTotalPrice() + " €");

        info.getChildren().addAll(name, datetime, price);

        row.getChildren().addAll(img, info);

        if (canModify) {

            VBox buttons = new VBox(8);

            Button modify = new Button("MODIFICAR");

            modify.setOnAction(e -> handleModify(r));

            Button cancel = new Button("CANCELAR");

            cancel.setOnAction(e -> handleCancel(r));

            buttons.getChildren().addAll(modify, cancel);

            row.getChildren().add(buttons);
        }

        return row;
    }

    private void handleModify(Reservation r) {

        InMemoryStore.setSelectedCourt(r.getCourt());

        InMemoryStore.setReservationToModify(r);

        SceneManager.navigateTo("reserve-view.fxml");
    }

    private void handleCancel(Reservation r) {

        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);

        confirm.setContentText("¿Cancelar reserva?");

        confirm.showAndWait().ifPresent(response -> {

            if (response == ButtonType.OK) {

                reservationDAO.delete(r);

                showReservations(true);
            }
        });
    }

    @FXML
    private void handleProximas() {

        showReservations(true);
    }

    @FXML
    private void handlePasadas() {

        showReservations(false);
    }

    @FXML private void handleInicio()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handlePistas()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handleMisReservas() {}
    @FXML private void handleFavoritos()   { SceneManager.navigateTo("favorites-view.fxml"); }
    @FXML private void handleAjustes()     { SceneManager.navigateTo("settings-view.fxml"); }
}
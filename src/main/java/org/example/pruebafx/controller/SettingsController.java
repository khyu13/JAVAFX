package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import org.example.pruebafx.util.InMemoryStore;
import org.example.pruebafx.util.SceneManager;

import java.net.URL;
import java.util.ResourceBundle;

public class SettingsController implements Initializable {

    @FXML private Label userLabel;
    @FXML private Label profileEmail;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        userLabel.setText(InMemoryStore.getCurrentUser());
        profileEmail.setText(InMemoryStore.getCurrentUser());
    }

    @FXML
    private void handlePayment() {
        showInfo("Métodos de pago",
                "Aquí podrás gestionar tus tarjetas y métodos de pago.");
    }

    @FXML
    private void handleNotifications() {
        showInfo("Notificaciones",
                "Aquí podrás configurar tus preferencias de notificaciones.");
    }

    @FXML
    private void handleProfile() {
        showInfo("Perfil",
                "Aquí podrás administrar tu perfil y datos personales.");
    }

    @FXML
    private void handleLocation() {
        showInfo("Ubicación y privacidad",
                "Aquí podrás gestionar tu dirección y privacidad.");
    }

    @FXML
    private void handleReminders() {
        showInfo("Recordatorios",
                "Aquí podrás configurar recordatorios para tus reservas.");
    }

    @FXML
    private void handleLogout() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Cerrar sesión");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Seguro que quieres cerrar sesión?");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                InMemoryStore.setCurrentUser("Usuario");
                InMemoryStore.setLoggedUser(null);
                SceneManager.setSmallWindow();
                SceneManager.navigateTo("login-view.fxml");
            }
        });
    }

    private void showInfo(String title, String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML private void handleInicio()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handlePistas()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handleMisReservas() { SceneManager.navigateTo("my-reservations-view.fxml"); }
    @FXML private void handleFavoritos()   { SceneManager.navigateTo("favorites-view.fxml"); }
    @FXML private void handleAjustes()     { /* ya estamos aquí */ }
}
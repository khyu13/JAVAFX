package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import org.example.pruebafx.util.SceneManager;
import org.example.pruebafx.util.SessionManager;

import java.net.URL;
import java.util.ResourceBundle;

public class SettingsController implements Initializable {

    @FXML private Label userLabel;
    @FXML private Label profileEmail;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        userLabel.setText(SessionManager.getCurrentUserName());
        if (SessionManager.getLoggedUser() != null) {
            profileEmail.setText(SessionManager.getLoggedUser().getEmail());
        }
    }

    @FXML private void handlePayment()       { showInfo("Métodos de pago", "Aquí podrás gestionar tus tarjetas."); }
    @FXML private void handleNotifications() { showInfo("Notificaciones", "Aquí podrás configurar notificaciones."); }
    @FXML private void handleProfile()       { showInfo("Perfil", "Aquí podrás administrar tu perfil."); }
    @FXML private void handleLocation()      { showInfo("Ubicación", "Aquí podrás gestionar tu dirección."); }
    @FXML private void handleReminders()     { showInfo("Recordatorios", "Aquí podrás configurar recordatorios."); }

    @FXML
    private void handleLogout() {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Cerrar sesión");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Seguro que quieres cerrar sesión?");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                SessionManager.logout();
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
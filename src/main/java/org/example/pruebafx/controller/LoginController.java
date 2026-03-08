package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.pruebafx.model.User;
import org.example.pruebafx.service.AuthService;
import org.example.pruebafx.util.InMemoryStore;
import org.example.pruebafx.util.SceneManager;

public class LoginController {

    @FXML private TextField loginUser;
    @FXML private PasswordField loginPass;

    @FXML private TextField regName;
    @FXML private TextField regPhone;
    @FXML private TextField regEmail;
    @FXML private PasswordField regPass;
    @FXML private PasswordField regPassConfirm;

    private final AuthService authService = new AuthService();

    @FXML
    private void handleLogin() {

        String email = loginUser.getText();
        String pass  = loginPass.getText();

        if (email.isEmpty() || pass.isEmpty()) {
            showAlert(Alert.AlertType.WARNING,
                    "Campos vacíos",
                    "Introduce email y contraseña.");
            return;
        }

        try {

            User user = authService.login(email, pass);

            InMemoryStore.setLoggedUser(user);
            InMemoryStore.setCurrentUser(user.getName());

            SceneManager.navigateTo("dashboard-view.fxml");

        } catch (IllegalArgumentException e) {

            showAlert(Alert.AlertType.ERROR,
                    "Error",
                    e.getMessage());
        }
    }

    @FXML
    private void handleRegister() {

        String name = regName.getText();
        String email = regEmail.getText();
        String phone = regPhone.getText();
        String pass = regPass.getText();
        String confirm = regPassConfirm.getText();

        try {

            authService.register(name, email, phone, pass, confirm);

            showAlert(Alert.AlertType.INFORMATION,
                    "Registro correcto",
                    "Usuario creado correctamente. Ya puedes iniciar sesión.");

            SceneManager.navigateTo("login-view.fxml");

        } catch (IllegalArgumentException e) {

            showAlert(Alert.AlertType.ERROR,
                    "Error",
                    e.getMessage());
        }
    }

    @FXML
    private void handleGoRegister() {
        SceneManager.navigateTo("register-view.fxml");
    }

    @FXML
    private void handleBackToLogin() {
        SceneManager.navigateTo("login-view.fxml");
    }

    @FXML
    private void handleForgotPassword() {
        SceneManager.setSmallWindow();
        SceneManager.navigateTo("forgot-password-view.fxml");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {

        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.example.pruebafx.util.InMemoryStore;
import org.example.pruebafx.util.SceneManager;

public class ForgotPasswordController {

    // Pantalla 1 - introducir contacto
    @FXML private TextField contactField;

    // Pantalla 2 - introducir código
    @FXML private TextField codeField;
    @FXML private Label infoLabel;

    // Pantalla 3 - nueva contraseña
    @FXML private PasswordField newPassField;
    @FXML private PasswordField confirmPassField;

    // Código simulado
    private static final String FAKE_CODE = "1234";
    private static String contactUsed = "";

    // ===== PANTALLA 1 =====
    @FXML
    private void handleSendCode() {
        String contact = contactField.getText().trim();

        if (contact.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Campo vacío",
                    "Introduce tu teléfono o correo.");
            return;
        }

        contactUsed = contact;

        // Simulamos envío del código
        showAlert(Alert.AlertType.INFORMATION, "Código enviado",
                "Hemos enviado el código 1234 a: " + contact +
                        "\n(En producción sería un código real)");

        SceneManager.navigateTo("verify-code-view.fxml");
    }

    // ===== PANTALLA 2 =====
    @FXML
    private void handleVerifyCode() {
        if (codeField == null || codeField.getText().isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Campo vacío",
                    "Introduce el código recibido.");
            return;
        }

        if (!codeField.getText().equals(FAKE_CODE)) {
            showAlert(Alert.AlertType.ERROR, "Código incorrecto",
                    "El código introducido no es válido.");
            return;
        }

        SceneManager.navigateTo("new-password-view.fxml");
    }

    // ===== PANTALLA 3 =====
    @FXML
    private void handleChangePassword() {
        String newPass     = newPassField.getText();
        String confirmPass = confirmPassField.getText();

        if (newPass.isEmpty() || confirmPass.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Campos vacíos",
                    "Rellena los dos campos.");
            return;
        }

        if (!newPass.equals(confirmPass)) {
            showAlert(Alert.AlertType.ERROR, "Error",
                    "Las contraseñas no coinciden.");
            return;
        }

        if (newPass.length() < 6) {
            showAlert(Alert.AlertType.WARNING, "Contraseña débil",
                    "La contraseña debe tener al menos 6 caracteres.");
            return;
        }

        showAlert(Alert.AlertType.INFORMATION, "¡Listo!",
                "Contraseña cambiada correctamente. Ya puedes iniciar sesión.");

        SceneManager.setSmallWindow();
        SceneManager.navigateTo("login-view.fxml");
    }

    @FXML
    private void handleBack() {
        SceneManager.navigateTo("login-view.fxml");
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}

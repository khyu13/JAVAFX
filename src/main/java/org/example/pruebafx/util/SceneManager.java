package org.example.pruebafx.util;

import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.pruebafx.HelloApplication;

import java.io.IOException;

public class SceneManager {

    private static Stage stage;

    // Guardamos el Stage principal al arrancar la app
    public static void setStage(Stage s) {
        stage = s;
    }
    public static void setSmallWindow() {
        stage.setResizable(false);
        stage.setMaximized(false);
        stage.setWidth(420);
        stage.setHeight(580);
        stage.centerOnScreen();
    }

    // Método que cambia la pantalla
    public static void navigateTo(String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(
                    HelloApplication.class.getResource("fxml/" + fxmlFile)
            );
            Scene scene = new Scene(loader.load());

            // Si vamos al dashboard, expandimos la ventana
            if (fxmlFile.equals("dashboard-view.fxml")) {
                stage.setResizable(true);
                stage.setMaximized(true);
            }

            stage.setScene(scene);
        } catch (IOException e) {
            System.err.println("Error cargando: " + fxmlFile);
            e.printStackTrace();
        }
    }
}
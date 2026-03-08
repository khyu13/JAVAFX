package org.example.pruebafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.pruebafx.util.HibernateUtil;
import org.example.pruebafx.util.SceneManager;
import java.io.IOException;

public class HelloApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        SceneManager.setStage(stage);

        System.out.println("Inicializando Hibernate...");
        try {
            HibernateUtil.getSessionFactory();
            System.out.println(" Hibernate inicializado correctamente!");
        } catch (Exception e) {
            System.err.println(" Error inicializando Hibernate:");
            e.printStackTrace();
        }

        FXMLLoader fxmlLoader = new FXMLLoader(
                HelloApplication.class.getResource("fxml/login-view.fxml")
        );
        Scene scene = new Scene(fxmlLoader.load(), 420, 580);
        stage.setTitle("JORA - Reserva Pistas");
        stage.setResizable(false);
        stage.setMaximized(false);
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
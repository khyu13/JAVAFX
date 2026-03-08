package org.example.pruebafx;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.example.pruebafx.dao.CourtDAO;
import org.example.pruebafx.dao.SportDAO;
import org.example.pruebafx.dao.UserDAO;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Sport;
import org.example.pruebafx.model.User;
import org.example.pruebafx.util.HibernateUtil;
import org.example.pruebafx.util.SceneManager;

import java.io.IOException;
import java.util.List;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        SceneManager.setStage(stage);

        System.out.println("Inicializando Hibernate...");
        try {
            HibernateUtil.getSessionFactory();
            System.out.println("Hibernate inicializado correctamente!");
            initDatabase();
        } catch (Exception e) {
            System.err.println("Error inicializando Hibernate:");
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

    private void initDatabase() {
        SportDAO sportDAO = new SportDAO();
        CourtDAO courtDAO = new CourtDAO();
        UserDAO userDAO = new UserDAO();

        // Solo inicializar si la BD está vacía
        if (!sportDAO.findAll().isEmpty()) {
            System.out.println("BD ya inicializada, cargando datos...");
            return;
        }

        System.out.println("Inicializando datos en la BD...");

        // Deportes
        Sport padel      = new Sport("Pádel");
        Sport tenis      = new Sport("Tenis");
        Sport futbol     = new Sport("Fútbol");
        Sport baloncesto = new Sport("Baloncesto");
        Sport balonmano  = new Sport("Balonmano");
        Sport hockey     = new Sport("Hockey");
        Sport pingpong   = new Sport("Ping Pong");

        for (Sport s : List.of(padel, tenis, futbol, baloncesto, balonmano, hockey, pingpong)) {
            sportDAO.save(s);
        }

        // Pistas
        List<Court> courts = List.of(
                new Court("Pista Pádel 1",      padel,      15, "Avenida de los Europeos", "DISPONIBLE",       "padel1.jpg"),
                new Court("Pista Pádel 2",      padel,      15, "Avenida de los Europeos", "DISPONIBLE",       "padel2.jpg"),
                new Court("Pista Pádel 3",      padel,      18, "Calle Mayor 12",           "EN MANTENIMIENTO", "padel3.jpg"),
                new Court("Pista Pádel 4",      padel,      18, "Calle Mayor 12",           "NO DISPONIBLE",    "padel4.jpg"),
                new Court("Pista Tenis 1",      tenis,      20, "Avenida de las Americas",  "DISPONIBLE",       "tenis1.jpg"),
                new Court("Pista Tenis 2",      tenis,      20, "Avenida de las Americas",  "DISPONIBLE",       "tenis2.jpg"),
                new Court("Pista Tenis 3",      tenis,      22, "Calle Alameda 76",          "EN MANTENIMIENTO", "tenis3.jpg"),
                new Court("Pista Tenis 4",      tenis,      22, "Calle Alameda 76",          "NO DISPONIBLE",    "tenis4.jpg"),
                new Court("Campo Fútbol 1",     futbol,     30, "Calle Alameda 76",          "DISPONIBLE",       "futbol1.jpg"),
                new Court("Campo Fútbol 2",     futbol,     30, "Calle Alameda 76",          "DISPONIBLE",       "futbol2.jpg"),
                new Court("Campo Fútbol 3",     futbol,     35, "Avenida del Deporte 5",     "EN MANTENIMIENTO", "futbol3.jpg"),
                new Court("Campo Fútbol 4",     futbol,     35, "Avenida del Deporte 5",     "NO DISPONIBLE",    "futbol4.jpg"),
                new Court("Pista Baloncesto 1", baloncesto, 20, "Polideportivo Central",     "DISPONIBLE",       "baloncesto1.jpg"),
                new Court("Pista Baloncesto 2", baloncesto, 20, "Polideportivo Central",     "DISPONIBLE",       "baloncesto2.jpg"),
                new Court("Pista Baloncesto 3", baloncesto, 22, "Calle Norte 8",             "EN MANTENIMIENTO", "baloncesto3.jpg"),
                new Court("Pista Baloncesto 4", baloncesto, 22, "Calle Norte 8",             "NO DISPONIBLE",    "baloncesto4.jpg"),
                new Court("Pista Balonmano 1",  balonmano,  18, "Polideportivo Central",     "DISPONIBLE",       "balonmano1.jpg"),
                new Court("Pista Balonmano 2",  balonmano,  18, "Polideportivo Central",     "DISPONIBLE",       "balonmano2.jpg"),
                new Court("Pista Balonmano 3",  balonmano,  20, "Avenida del Deporte 5",     "EN MANTENIMIENTO", "balonmano3.jpg"),
                new Court("Pista Balonmano 4",  balonmano,  20, "Avenida del Deporte 5",     "NO DISPONIBLE",    "balonmano4.jpg"),
                new Court("Pista Hockey 1",     hockey,     25, "Calle Sur 15",              "DISPONIBLE",       "hockey1.jpg"),
                new Court("Pista Hockey 2",     hockey,     25, "Calle Sur 15",              "DISPONIBLE",       "hockey2.jpg"),
                new Court("Pista Hockey 3",     hockey,     28, "Avenida de los Europeos",   "EN MANTENIMIENTO", "hockey3.jpg"),
                new Court("Pista Hockey 4",     hockey,     28, "Avenida de los Europeos",   "NO DISPONIBLE",    "hockey4.jpg"),
                new Court("Mesa Ping Pong 1",   pingpong,   10, "Polideportivo Central",     "DISPONIBLE",       "pingpong1.jpg"),
                new Court("Mesa Ping Pong 2",   pingpong,   10, "Polideportivo Central",     "DISPONIBLE",       "pingpong2.jpg"),
                new Court("Mesa Ping Pong 3",   pingpong,   12, "Calle Mayor 12",            "EN MANTENIMIENTO", "pingpong3.jpg"),
                new Court("Mesa Ping Pong 4",   pingpong,   12, "Calle Mayor 12",            "NO DISPONIBLE",    "pingpong4.jpg")
        );
        for (Court c : courts) courtDAO.save(c);

        // Usuario admin por defecto
        if (userDAO.findByEmail("admin@jora.com") == null) {
            userDAO.save(new User("Administrador", "admin@jora.com", "600000000", "admin123", "ADMIN"));
        }
        // Usuario normal por defecto
        if (userDAO.findByEmail("user@jora.com") == null) {
            userDAO.save(new User("Usuario Demo", "user@jora.com", "600000001", "user123", "USER"));
        }

        System.out.println("BD inicializada con todos los datos!");
    }

    public static void main(String[] args) {
        launch();
    }
}
package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import org.example.pruebafx.dao.CourtDAO;
import org.example.pruebafx.dao.UserDAO;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.User;
import org.example.pruebafx.util.SceneManager;
import org.example.pruebafx.util.SessionManager;

import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

public class DashboardController implements Initializable {

    @FXML private Label userLabel;
    @FXML private FlowPane courtsContainer;
    @FXML private TextField searchField;
    @FXML private DatePicker filterDate;
    @FXML private ComboBox<String> filterSport;
    @FXML private Button btnAdmin;

    private final CourtDAO courtDAO = new CourtDAO();
    private final UserDAO userDAO = new UserDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        User user = SessionManager.getLoggedUser();
        userLabel.setText(user != null ? user.getName() : "Usuario");
        // Mostrar botón Admin solo si el usuario es ADMIN
        if (user != null && !"ADMIN".equals(user.getRole())) {
        }
        // Ocultar botón Admin si no es ADMIN
        if (user == null || !"ADMIN".equals(user.getRole())) {
            btnAdmin.setVisible(false);
            btnAdmin.setManaged(false);
        }

        filterSport.getItems().add("Todos");
        courtDAO.findAllSportNames().forEach(s -> filterSport.getItems().add(s));
        filterSport.setValue("Todos");

        loadCourts(courtDAO.findAll());


    }

    private void loadCourts(List<Court> courts) {
        courtsContainer.getChildren().clear();
        for (Court court : courts) {
            courtsContainer.getChildren().add(createCourtCard(court));
        }
    }

    private VBox createCourtCard(Court court) {
        VBox card = new VBox(8);
        card.getStyleClass().add("court-card");
        card.setAlignment(Pos.TOP_CENTER);
        card.setPrefWidth(200);

        ImageView img = new ImageView();
        img.setFitWidth(190);
        img.setFitHeight(120);
        img.setPreserveRatio(false);
        try {
            img.setImage(new Image(Objects.requireNonNull(
                    getClass().getResourceAsStream(
                            "/org/example/pruebafx/images/" + court.getImageFile()))));
        } catch (Exception e) { /* sin imagen */ }

        Label name  = new Label(court.getName());
        name.getStyleClass().add("court-name");

        Label price = new Label(court.getPricePerHour() + "€/h");
        price.getStyleClass().add("court-price");

        Label addr  = new Label("📍 " + court.getAddress());
        addr.getStyleClass().add("court-address");
        addr.setWrapText(true);

        Label badge = new Label(court.getStatus());
        badge.getStyleClass().add("badge");
        badge.getStyleClass().add(getBadgeStyle(court.getStatus()));

        // Botón favorito
        ImageView heartIcon = new ImageView();
        heartIcon.setFitWidth(20);
        heartIcon.setFitHeight(20);

        Runnable updateIcon = () -> {
            User u = SessionManager.getLoggedUser();
            boolean isFav = u != null && u.getFavoriteCourts().stream()
                    .anyMatch(f -> f.getId() == court.getId());
            try {
                String icon = isFav
                        ? "/org/example/pruebafx/images/icon-heart-filled.png"
                        : "/org/example/pruebafx/images/icon-heart.png";
                heartIcon.setImage(new Image(Objects.requireNonNull(
                        getClass().getResourceAsStream(icon))));
            } catch (Exception ex) { /* sin imagen */ }
        };
        updateIcon.run();

        Button favBtn = new Button();
        favBtn.setGraphic(heartIcon);
        favBtn.getStyleClass().add("btn-fav");
        favBtn.setOnAction(e -> {
            User u = SessionManager.getLoggedUser();
            if (u == null) return;
            boolean isFav = u.getFavoriteCourts().stream()
                    .anyMatch(f -> f.getId() == court.getId());
            if (isFav) {
                u.removeFavoriteCourt(court);
            } else {
                u.addFavoriteCourt(court);
            }
            userDAO.update(u);
            updateIcon.run();
        });

        HBox favRow = new HBox(favBtn);
        favRow.setAlignment(Pos.TOP_RIGHT);
        favRow.setStyle("-fx-padding: 6 6 0 0;");

        card.getChildren().addAll(favRow, img, name, price, addr, badge);
        card.setOnMouseClicked(e -> {
            if (!court.getStatus().equals("DISPONIBLE")) {
                Alert alert = new Alert(Alert.AlertType.WARNING);
                alert.setTitle("Pista no disponible");
                alert.setHeaderText(null);
                alert.setContentText("Esta pista está " + court.getStatus() + " y no se puede reservar.");
                alert.showAndWait();
                return;
            }
            SessionManager.setSelectedCourt(court);
            SceneManager.navigateTo("reserve-view.fxml");
        });

        return card;
    }

    private String getBadgeStyle(String status) {
        return switch (status) {
            case "DISPONIBLE"    -> "badge-green";
            case "NO DISPONIBLE" -> "badge-red";
            default              -> "badge-orange";
        };
    }

    @FXML private void handleInicio()      { loadCourts(courtDAO.findAll()); }
    @FXML private void handlePistas()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handleMisReservas() { SceneManager.navigateTo("my-reservations-view.fxml"); }
    @FXML private void handleFavoritos()   { SceneManager.navigateTo("favorites-view.fxml"); }
    @FXML private void handleAjustes()     { SceneManager.navigateTo("settings-view.fxml"); }
    @FXML private void handleAdmin()       { SceneManager.navigateTo("admin-view.fxml"); }

    @FXML
    private void handleSearch() {
        String text  = searchField.getText().toLowerCase();
        String sport = filterSport.getValue();

        List<Court> filtered = courtDAO.findAll().stream()
                .filter(c -> text.isEmpty() || c.getName().toLowerCase().contains(text))
                .filter(c -> sport == null || sport.equals("Todos") ||
                        c.getSport().equalsIgnoreCase(sport))
                .toList();

        loadCourts(filtered);
    }
}
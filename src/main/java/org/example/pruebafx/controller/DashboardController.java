package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.util.InMemoryStore;
import org.example.pruebafx.util.SceneManager;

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

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        userLabel.setText(InMemoryStore.getCurrentUser());

        filterSport.getItems().add("Todos");
        filterSport.getItems().addAll(InMemoryStore.getSports());
        filterSport.setValue("Todos");

        loadCourts(InMemoryStore.getCourts());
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

        // Imagen
        ImageView img = new ImageView();
        img.setFitWidth(190);
        img.setFitHeight(120);
        img.setPreserveRatio(false);
        try {
            img.setImage(new Image(Objects.requireNonNull(
                    getClass().getResourceAsStream(
                            "/org/example/pruebafx/images/" + court.getImageFile()
                    )
            )));
        } catch (Exception e) { /* sin imagen */ }

        Label name = new Label(court.getName());
        name.getStyleClass().add("court-name");

        Label price = new Label(court.getPricePerHour() + "€/h");
        price.getStyleClass().add("court-price");

        Label addr = new Label("📍 " + court.getAddress());
        addr.getStyleClass().add("court-address");
        addr.setWrapText(true);

        Label badge = new Label(court.getStatus());
        badge.getStyleClass().add("badge");
        badge.getStyleClass().add(getBadgeStyle(court.getStatus()));

        // Botón favorito
        ImageView heartIcon = new ImageView();
        heartIcon.setFitWidth(20);
        heartIcon.setFitHeight(20);
        heartIcon.setPreserveRatio(true);

        Runnable updateIcon = () -> {
            try {
                String iconFile = InMemoryStore.isFavorite(court)
                        ? "/org/example/pruebafx/images/icon-heart-filled.png"
                        : "/org/example/pruebafx/images/icon-heart.png";
                heartIcon.setImage(new Image(
                        Objects.requireNonNull(
                                getClass().getResourceAsStream(iconFile)
                        )
                ));
            } catch (Exception ex) { /* sin imagen */ }
        };

        updateIcon.run();

        Button favBtn = new Button();
        favBtn.setGraphic(heartIcon);
        favBtn.getStyleClass().add("btn-fav");
        favBtn.setOnAction(e -> {
            if (InMemoryStore.isFavorite(court)) {
                InMemoryStore.removeFavorite(court);
            } else {
                InMemoryStore.addFavorite(court);
            }
            updateIcon.run();
        });

        HBox favRow = new HBox(favBtn);
        favRow.setAlignment(Pos.TOP_RIGHT);
        favRow.setStyle("-fx-padding: 6 6 0 0;");

        card.getChildren().addAll(favRow, img, name, price, addr, badge);

        card.setOnMouseClicked(e -> {
            InMemoryStore.setSelectedCourt(court);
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

    @FXML private void handleInicio()      { /* ya estamos aquí */ }
    @FXML private void handlePistas()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handleMisReservas() { SceneManager.navigateTo("my-reservations-view.fxml"); }
    @FXML private void handleFavoritos()   { SceneManager.navigateTo("favorites-view.fxml"); }
    @FXML private void handleAjustes()     { SceneManager.navigateTo("settings-view.fxml"); }
    @FXML private void handleAdmin()       { SceneManager.navigateTo("admin-view.fxml"); }

    @FXML
    private void handleSearch() {
        String text  = searchField.getText().toLowerCase();
        String sport = filterSport.getValue();

        List<Court> filtered = InMemoryStore.getCourts().stream()
                .filter(c -> text.isEmpty() ||
                        c.getName().toLowerCase().contains(text))
                .filter(c -> sport == null || sport.equals("Todos") ||
                        c.getSport().equalsIgnoreCase(sport))
                .toList();

        loadCourts(filtered);
    }

    public void setUser(String username) {
        if (userLabel != null) userLabel.setText(username);
    }
}
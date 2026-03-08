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
import java.util.ResourceBundle;

public class FavoritesController implements Initializable {

    @FXML private Label userLabel;
    @FXML private HBox favoritesContainer;

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        userLabel.setText(InMemoryStore.getCurrentUser());
        loadFavorites();
    }

    private void loadFavorites() {
        favoritesContainer.getChildren().clear();

        if (InMemoryStore.getFavorites().isEmpty()) {
            Label empty = new Label("No tienes pistas favoritas todavía.\n" + "Pulsa el corazon en cualquier pista para añadirla.");
            empty.getStyleClass().add("court-address");
            empty.setWrapText(true);
            favoritesContainer.getChildren().add(empty);
            return;
        }

        for (Court court : InMemoryStore.getFavorites()) {
            favoritesContainer.getChildren().add(createFavCard(court));
        }
    }

    private VBox createFavCard(Court court) {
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
            img.setImage(new Image(getClass().getResourceAsStream("/org/example/pruebafx/images/" + court.getImageFile())));
        } catch (Exception e) { /* sin imagen */ }

        Label name  = new Label(court.getName());
        name.getStyleClass().add("court-name");

        Label price = new Label(court.getPricePerHour() + "€/h");
        price.getStyleClass().add("court-price");

        Label addr  = new Label( court.getAddress());
        addr.getStyleClass().add("court-address");
        addr.setWrapText(true);

        // Botón quitar de favoritos
        Button removeFav = new Button("❤ Quitar");
        removeFav.getStyleClass().add("btn-cancel");
        removeFav.setOnAction(e -> {
            InMemoryStore.removeFavorite(court);
            loadFavorites();
        });

        // Botón reservar
        Button reserve = new Button("Seleccionar Horario");
        reserve.getStyleClass().add("btn-primary");
        reserve.setOnAction(e -> {
            InMemoryStore.setSelectedCourt(court);
            SceneManager.navigateTo("reserve-view.fxml");
        });

        card.getChildren().addAll(img, name, price, addr, removeFav, reserve);
        return card;
    }

    @FXML private void handleInicio()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handlePistas()      { SceneManager.navigateTo("dashboard-view.fxml"); }
    @FXML private void handleMisReservas() { SceneManager.navigateTo("my-reservations-view.fxml"); }
    @FXML private void handleFavoritos()   { /* ya estamos aquí */ }
    @FXML private void handleAjustes()     { SceneManager.navigateTo("settings-view.fxml"); }
}
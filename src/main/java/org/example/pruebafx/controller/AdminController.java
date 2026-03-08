package org.example.pruebafx.controller;

import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import org.example.pruebafx.model.Court;
import org.example.pruebafx.model.Sport;
import org.example.pruebafx.dao.CourtDAO;
import org.example.pruebafx.dao.SportDAO;
import org.example.pruebafx.util.InMemoryStore;
import org.example.pruebafx.util.SceneManager;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

public class AdminController implements Initializable {

    @FXML private Button btnPistas;
    @FXML private Button btnDeportes;
    @FXML private VBox panelPistas;
    @FXML private VBox panelDeportes;

    // Formulario pista
    @FXML private Label formTitle;
    @FXML private TextField courtNameField;
    @FXML private TextField courtAddressField;
    @FXML private TextField courtPriceField;
    @FXML private ComboBox<String> courtSportField;
    @FXML private ComboBox<String> courtStatusField;
    @FXML private ComboBox<String> courtImageField;
    @FXML private ImageView imagePreview;
    @FXML private Button saveCourtBtn;
    @FXML private VBox courtsAdminContainer;

    // Formulario deporte
    @FXML private TextField sportNameField;
    @FXML private VBox sportsContainer;

    // Para saber si estamos editando
    private Court editingCourt = null;

    // DAOs
    private final CourtDAO courtDAO = new CourtDAO();
    private final SportDAO sportDAO = new SportDAO();

    @Override
    public void initialize(URL url, ResourceBundle rb) {
        // Rellenar combo deportes
        courtSportField.getItems().addAll(InMemoryStore.getSports());

        // Rellenar combo estados
        courtStatusField.getItems().addAll(
                "DISPONIBLE", "NO DISPONIBLE", "EN MANTENIMIENTO"
        );

        // Rellenar combo imágenes
        List<String> imageNames = List.of(
                "padel1.jpg","padel2.jpg","padel3.jpg","padel4.jpg",
                "tenis1.jpg","tenis2.jpg","tenis3.jpg","tenis4.jpg",
                "futbol1.jpg","futbol2.jpg","futbol3.jpg","futbol4.jpg",
                "baloncesto1.jpg","baloncesto2.jpg","baloncesto3.jpg","baloncesto4.jpg",
                "balonmano1.jpg","balonmano2.jpg","balonmano3.jpg","balonmano4.jpg",
                "hockey1.jpg","hockey2.jpg","hockey3.jpg","hockey4.jpg",
                "pingpong1.jpg","pingpong2.jpg","pingpong3.jpg","pingpong4.jpg"
        );
        courtImageField.getItems().addAll(imageNames);

        loadCourtsAdmin();
        loadSports();
    }

    // ===== TABS =====
    @FXML
    private void handleTabPistas() {
        panelPistas.setVisible(true);
        panelPistas.setManaged(true);
        panelDeportes.setVisible(false);
        panelDeportes.setManaged(false);
        btnPistas.getStyleClass().setAll("tab-btn-active");
        btnDeportes.getStyleClass().setAll("tab-btn");
    }

    @FXML
    private void handleTabDeportes() {
        panelDeportes.setVisible(true);
        panelDeportes.setManaged(true);
        panelPistas.setVisible(false);
        panelPistas.setManaged(false);
        btnDeportes.getStyleClass().setAll("tab-btn-active");
        btnPistas.getStyleClass().setAll("tab-btn");
    }

    // ===== PISTAS =====
    private void loadCourtsAdmin() {
        courtsAdminContainer.getChildren().clear();
        for (Court court : InMemoryStore.getCourts()) {
            courtsAdminContainer.getChildren().add(createAdminCourtRow(court));
        }
    }

    private HBox createAdminCourtRow(Court court) {
        HBox row = new HBox(16);
        row.getStyleClass().add("reservation-row");
        row.setAlignment(Pos.CENTER_LEFT);

        // Imagen
        ImageView img = new ImageView();
        img.setFitWidth(80);
        img.setFitHeight(50);
        img.setPreserveRatio(false);
        try {
            img.setImage(new Image(getClass().getResourceAsStream(
                    "/org/example/pruebafx/images/" + court.getImageFile()
            )));
        } catch (Exception e) { /* sin imagen */ }

        // Info
        VBox info = new VBox(4);
        HBox.setHgrow(info, Priority.ALWAYS);
        Label name   = new Label(court.getName());
        name.getStyleClass().add("court-name");
        Label sport  = new Label(court.getSport() + " · " +
                court.getPricePerHour() + "€/h");
        sport.getStyleClass().add("court-address");
        Label status = new Label(court.getStatus());
        status.getStyleClass().add("badge");
        status.getStyleClass().add(getBadgeStyle(court.getStatus()));
        info.getChildren().addAll(name, sport, status);

        // Botones
        Button edit = new Button("EDITAR");
        edit.getStyleClass().add("btn-modify");
        edit.setOnAction(e -> fillFormForEdit(court));

        Button delete = new Button("ELIMINAR");
        delete.getStyleClass().add("btn-cancel");
        delete.setOnAction(e -> handleDeleteCourt(court));

        row.getChildren().addAll(img, info, edit, delete);
        return row;
    }

    private void fillFormForEdit(Court court) {
        editingCourt = court;
        formTitle.setText("Editar Pista");
        courtNameField.setText(court.getName());
        courtAddressField.setText(court.getAddress());
        courtPriceField.setText(String.valueOf(court.getPricePerHour()));
        courtSportField.setValue(court.getSport());
        courtStatusField.setValue(court.getStatus());
        courtImageField.setValue(court.getImageFile());
        handleImageSelected();
        saveCourtBtn.setText("ACTUALIZAR PISTA");
    }

    @FXML
    private void handleImageSelected() {
        String selected = courtImageField.getValue();
        if (selected == null) return;
        try {
            imagePreview.setImage(new Image(
                    getClass().getResourceAsStream(
                            "/org/example/pruebafx/images/" + selected
                    )
            ));
        } catch (Exception e) {
            imagePreview.setImage(null);
        }
    }

    @FXML
    private void handleSaveCourt() {
        String name     = courtNameField.getText();
        String address  = courtAddressField.getText();
        String priceStr = courtPriceField.getText();
        String sportName = courtSportField.getValue();
        String status   = courtStatusField.getValue();
        String image    = courtImageField.getValue();

        if (name.isEmpty() || address.isEmpty() || priceStr.isEmpty()
                || sportName == null || status == null) {
            showAlert(Alert.AlertType.WARNING, "Campos vacíos",
                    "Por favor rellena todos los campos.");
            return;
        }

        double price;
        try {
            price = Double.parseDouble(priceStr);
        } catch (NumberFormatException e) {
            showAlert(Alert.AlertType.ERROR, "Error",
                    "El precio debe ser un número válido.");
            return;
        }

        // ✅ OBTENER SPORT DESDE LA BD
        Sport sport = sportDAO.findByName(sportName);
        if (sport == null) {
            showAlert(Alert.AlertType.ERROR, "Error",
                    "El deporte no existe en la BD.");
            return;
        }

        if (editingCourt != null) {
            editingCourt.setName(name);
            editingCourt.setAddress(address);
            editingCourt.setPricePerHour(price);
            editingCourt.setSport(sport);
            editingCourt.setStatus(status);
            editingCourt.setImageFile(image == null ? "default.jpg" : image);
            showAlert(Alert.AlertType.INFORMATION, "Actualizado",
                    "Pista actualizada correctamente.");
        } else {
            // Crear nueva pista
            Court newCourt = new Court(name, sport, price,
                    address, status,
                    image == null ? "default.jpg" : image);
            InMemoryStore.addCourt(newCourt);
            showAlert(Alert.AlertType.INFORMATION, "Guardado",
                    "Pista añadida correctamente.");
        }

        handleClearForm();
        loadCourtsAdmin();
    }

    private void handleDeleteCourt(Court court) {
        Alert confirm = new Alert(Alert.AlertType.CONFIRMATION);
        confirm.setTitle("Eliminar pista");
        confirm.setHeaderText(null);
        confirm.setContentText("¿Seguro que quieres eliminar " +
                court.getName() + "?");
        confirm.showAndWait().ifPresent(response -> {
            if (response == ButtonType.OK) {
                InMemoryStore.removeCourt(court);
                loadCourtsAdmin();
            }
        });
    }

    @FXML
    private void handleClearForm() {
        editingCourt = null;
        formTitle.setText("Nueva Pista");
        courtNameField.clear();
        courtAddressField.clear();
        courtPriceField.clear();
        courtSportField.setValue(null);
        courtStatusField.setValue(null);
        courtImageField.setValue(null);
        imagePreview.setImage(null);
        saveCourtBtn.setText("GUARDAR PISTA");
    }

    // ===== DEPORTES =====
    private void loadSports() {
        sportsContainer.getChildren().clear();
        for (String sport : InMemoryStore.getSports()) {
            HBox row = new HBox(16);
            row.getStyleClass().add("reservation-row");
            row.setAlignment(Pos.CENTER_LEFT);

            Label name = new Label(sport);
            name.getStyleClass().add("court-name");
            HBox.setHgrow(name, Priority.ALWAYS);

            Button delete = new Button("ELIMINAR");
            delete.getStyleClass().add("btn-cancel");
            delete.setOnAction(e -> {
                InMemoryStore.removeSport(sport);
                loadSports();
            });

            row.getChildren().addAll(name, delete);
            sportsContainer.getChildren().add(row);
        }
    }

    @FXML
    private void handleAddSport() {
        String sport = sportNameField.getText().trim();
        if (sport.isEmpty()) {
            showAlert(Alert.AlertType.WARNING, "Campo vacío",
                    "Escribe el nombre del deporte.");
            return;
        }
        InMemoryStore.addSport(sport);
        sportNameField.clear();
        loadSports();
        courtSportField.getItems().setAll(InMemoryStore.getSports());
    }

    private String getBadgeStyle(String status) {
        return switch (status) {
            case "DISPONIBLE"    -> "badge-green";
            case "NO DISPONIBLE" -> "badge-red";
            default              -> "badge-orange";
        };
    }

    private void showAlert(Alert.AlertType type, String title, String msg) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    @FXML
    private void handleBack() {
        SceneManager.navigateTo("dashboard-view.fxml");
    }
}
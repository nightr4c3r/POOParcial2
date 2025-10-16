package com.nightr4c3r.parcial2;

import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;

public class HelloController {

    private static final ArrayList<Inmueble> INMUEBLES = new ArrayList<>();


    @FXML private ComboBox<Inmueble.TipoInmueble> tipoCombo;
    @FXML private TextField ciudadField;
    @FXML private TextField habitacionesField;
    @FXML private TextField pisosField;
    @FXML private TextField precioField;
    @FXML private TableView<Inmueble> inmueblesTableView;

    @FXML
    private void initialize() {

        if (tipoCombo != null) {
            tipoCombo.setItems(FXCollections.observableArrayList(Inmueble.TipoInmueble.values()));
            if (!tipoCombo.getItems().isEmpty()) {
                tipoCombo.getSelectionModel().selectFirst();
            }
        }

        if (inmueblesTableView != null) {
            inmueblesTableView.setItems(FXCollections.observableArrayList(INMUEBLES));
        }
    }


    @FXML
    private void onAgregarClick() {
        try {
            Inmueble.TipoInmueble tipo = tipoCombo.getValue();
            String ciudad = ciudadField.getText() == null ? "" : ciudadField.getText().trim();
            int habitaciones = Integer.parseInt(habitacionesField.getText().trim());
            int pisos = Integer.parseInt(pisosField.getText().trim());
            double precio = Double.parseDouble(precioField.getText().trim());

            if (ciudad.isEmpty()) {
                showAlert(Alert.AlertType.WARNING, "Validación", "La ciudad es obligatoria");
                return;
            }
            if (habitaciones < 0 || pisos < 0 || precio < 0) {
                showAlert(Alert.AlertType.WARNING, "Validación", "Valores numéricos no pueden ser negativos");
                return;
            }

            Inmueble nuevo = new Inmueble(tipo, ciudad, habitaciones, pisos, precio);
            INMUEBLES.add(nuevo);

            limpiarCampos();
            showAlert(Alert.AlertType.INFORMATION, "Éxito", "Inmueble agregado correctamente.");
        } catch (NumberFormatException ex) {
            showAlert(Alert.AlertType.ERROR, "Error de formato", "Verifica que habitaciones, pisos y precio tengan formato numérico válido.");
        }
    }

    @FXML
    private void onLimpiarClick() {
        limpiarCampos();
    }

    private void limpiarCampos() {
        if (ciudadField != null) ciudadField.clear();
        if (habitacionesField != null) habitacionesField.clear();
        if (pisosField != null) pisosField.clear();
        if (precioField != null) precioField.clear();
        if (tipoCombo != null && !tipoCombo.getItems().isEmpty()) {
            tipoCombo.getSelectionModel().selectFirst();
        }
    }


    @FXML
    private void onEliminarClick() {
        if (inmueblesTableView == null) return;
        Inmueble seleccionado = inmueblesTableView.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            showAlert(Alert.AlertType.WARNING, "Eliminar", "Selecciona un inmueble para eliminar.");
            return;
        }
        INMUEBLES.remove(seleccionado);
        inmueblesTableView.setItems(FXCollections.observableArrayList(INMUEBLES));
    }


    @FXML
    private void onIrAListaClick(javafx.event.ActionEvent e) {
        cambiarEscena((Node) e.getSource(), "list-view.fxml");
    }

    @FXML
    private void onIrAFormClick(javafx.event.ActionEvent e) {
        cambiarEscena((Node) e.getSource(), "form-view.fxml");
    }

    private void cambiarEscena(Node source, String fxml) {
        try {
            Stage stage = (Stage) source.getScene().getWindow();
            FXMLLoader loader = new FXMLLoader(HelloApplication.class.getResource(fxml));
            Scene scene = new Scene(loader.load(), 900, 500);
            stage.setScene(scene);
        } catch (IOException ex) {
            showAlert(Alert.AlertType.ERROR, "Navegación", "No se pudo cargar la vista: " + fxml);
        }
    }

    private void showAlert(Alert.AlertType type, String title, String content) {
        Alert alert = new Alert(type);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }
}

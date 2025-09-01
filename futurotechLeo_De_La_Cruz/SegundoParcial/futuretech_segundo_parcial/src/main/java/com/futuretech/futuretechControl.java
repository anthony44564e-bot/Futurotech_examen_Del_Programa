package com.futuretech;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.net.URL;
import java.time.LocalDateTime;
import java.util.Optional;
import java.util.ResourceBundle;

public class futuretechControl implements Initializable {

    @FXML
    private ComboBox<String> cbTipoMarcacion;


    @FXML
    private Button btregistrar;

    @FXML
    private TableColumn<asistenciafuture, String> colfecha;

    @FXML
    private TableColumn<asistenciafuture, String> colmar;

    @FXML
    private TableColumn<asistenciafuture, String> colnom;

    @FXML
    private TableView<asistenciafuture> tbla;

    @FXML
    private TextField txnombre;

  

    private ObservableList<asistenciafuture> listaAsistencia = FXCollections.observableArrayList();

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        cbTipoMarcacion.getItems().addAll("Entrada", "Salida");

        colnom.setCellValueFactory(new PropertyValueFactory<>("nombre"));
        colmar.setCellValueFactory(new PropertyValueFactory<>("tipoMarcacion"));
        colfecha.setCellValueFactory(new PropertyValueFactory<>("fechaHora"));
        tbla.setItems(listaAsistencia);
    }

    @FXML
    void registrar(ActionEvent event) {
        String nombre = txnombre.getText();
        String tipo = cbTipoMarcacion.getValue();
        String fechaHora = LocalDateTime.now().toString();

        if (nombre == null || nombre.isEmpty() || tipo == null) {
            Alert alerta = new Alert(Alert.AlertType.ERROR);
            alerta.setTitle("Error");
            alerta.setHeaderText("Faltan datos");
            alerta.setContentText("Debe ingresar el nombre y seleccionar el tipo de marcación.");
            alerta.showAndWait();
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmación");
        confirmacion.setHeaderText("¿Desea registrar la marcación?");
        Optional<ButtonType> resultado = confirmacion.showAndWait();

        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            asistenciafuture nuevo = new asistenciafuture(nombre, tipo, fechaHora);
            listaAsistencia.add(nuevo);

            // TODO: Aquí se puede guardar en base de datos con JDBC

            txnombre.clear();
            cbTipoMarcacion.getSelectionModel().clearSelection();
        }
    }

    @FXML
    void asistencia(ActionEvent event) {
       
    }
}

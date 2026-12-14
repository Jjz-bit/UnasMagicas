package org.unasmagicas.gestion.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import org.unasmagicas.gestion.app.AppNavigator;
import org.unasmagicas.gestion.model.PedidoUnas;
import org.unasmagicas.gestion.model.PedidoUnasRepository;

import java.time.LocalDate;
import java.util.Optional;

public class ListaController {
    @FXML private TableView<PedidoUnas> tablaPedidos;
    @FXML private TableColumn<PedidoUnas, String> colCodigo;
    @FXML private TableColumn<PedidoUnas, String> colTipo;
    @FXML private TableColumn<PedidoUnas, String> colClienta;
    @FXML private TableColumn<PedidoUnas, LocalDate> colFecha;
    @FXML private TableColumn<PedidoUnas, String> colEstado;
    @FXML private TableColumn<PedidoUnas, Integer> colTotal;

    private final PedidoUnasRepository repository = PedidoUnasRepository.getInstancia();

    @FXML
    public void initialize() {
        colCodigo.setCellValueFactory(new PropertyValueFactory<>("codigo"));
        colTipo.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTipoPedido()));
        colClienta.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getNombreClienta()));
        colFecha.setCellValueFactory(new PropertyValueFactory<>("fechaSolicitud"));
        colEstado.setCellValueFactory(new PropertyValueFactory<>("estado"));
        colTotal.setCellValueFactory(new PropertyValueFactory<>("precioTotal"));

        tablaPedidos.setItems(repository.getPedidos());
    }

    @FXML
    private void abrirFormulario() {
        AppNavigator.showView("form-view.fxml", "Nuevo Pedido - Uñas Mágicas");
    }

    @FXML
    private void editarPedido() {
        PedidoUnas seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            AppNavigator.showViewWithData("form-view.fxml", "Editar Pedido - Uñas Mágicas", seleccionado);
        } else {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un pedido de la tabla para editar.");
        }
    }

    @FXML
    private void eliminarPedido() {
        PedidoUnas seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado == null) {
            mostrarAlerta(Alert.AlertType.WARNING, "Selección requerida", "Selecciona un pedido de la tabla para eliminar.");
            return;
        }

        Alert confirmacion = new Alert(Alert.AlertType.CONFIRMATION);
        confirmacion.setTitle("Confirmar eliminación");
        confirmacion.setHeaderText("¿Eliminar el pedido " + seleccionado.getCodigo() + "?");
        confirmacion.setContentText("Esta acción eliminará el registro permanentemente de la base de datos.");

        Optional<ButtonType> resultado = confirmacion.showAndWait();
        if (resultado.isPresent() && resultado.get() == ButtonType.OK) {
            repository.eliminar(seleccionado);
            tablaPedidos.refresh();
        }
    }

    private void mostrarAlerta(Alert.AlertType tipo, String titulo, String mensaje) {
        Alert alerta = new Alert(tipo);
        alerta.setTitle(titulo);
        alerta.setHeaderText(null);
        alerta.setContentText(mensaje);
        alerta.showAndWait();
    }
}
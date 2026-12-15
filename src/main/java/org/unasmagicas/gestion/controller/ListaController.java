package org.unasmagicas.gestion.controller;

import javafx.beans.property.SimpleStringProperty;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import org.unasmagicas.gestion.app.AppNavigator;
import org.unasmagicas.gestion.model.PedidoUnas;
import org.unasmagicas.gestion.model.PedidoUnasRepository;

import java.time.LocalDate;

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
        }
    }

    @FXML
    private void eliminarPedido() {
        PedidoUnas seleccionado = tablaPedidos.getSelectionModel().getSelectedItem();
        if (seleccionado != null) {
            repository.eliminar(seleccionado);
        }
    }
}
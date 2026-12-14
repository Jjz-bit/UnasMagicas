package org.unasmagicas.gestion.controller;

import javafx.fxml.FXML;
import javafx.scene.control.*;
import org.unasmagicas.gestion.app.AppNavigator;
import org.unasmagicas.gestion.model.*;

import java.time.LocalDate;

public class FormController {
    @FXML private TextField txtCodigo;
    @FXML private ComboBox<String> cmbTipo;
    @FXML private DatePicker dpFecha;
    @FXML private TextField txtTono;
    @FXML private TextField txtDecorativos;
    @FXML private ComboBox<String> cmbEstado;

    @FXML private TextField txtRut;
    @FXML private TextField txtNombre;
    @FXML private TextField txtTelefono;

    @FXML private ComboBox<String> cmbTalla;
    @FXML private ComboBox<String> cmbLargo;
    @FXML private ComboBox<String> cmbTecnica;
    @FXML private ComboBox<String> cmbPunta;

    @FXML private Label lblError;

    private final PedidoUnasRepository repository = PedidoUnasRepository.getInstancia();
    private PedidoUnas pedidoEnEdicion = null;

    @FXML
    public void initialize() {
        cmbTipo.getItems().addAll("Set Press-On", "Manicura Esculpida");
        cmbEstado.getItems().addAll("Ingresado", "En diseño", "Listo para entrega", "Entregado");
        cmbTalla.getItems().addAll("XS", "S", "M", "L", "Personalizada");
        cmbLargo.getItems().addAll("Corto", "Medio", "Largo", "XL");
        cmbTecnica.getItems().addAll("Acrílico", "Polygel", "Soft gel");
        cmbPunta.getItems().addAll("Almendra", "Coffin", "Stiletto", "Cuadrada");

        cmbTipo.setValue("Set Press-On");
        cmbEstado.setValue("Ingresado");
        dpFecha.setValue(LocalDate.now());
        actualizarCamposSegunTipo();

        cmbTipo.setOnAction(e -> actualizarCamposSegunTipo());
    }

    private void actualizarCamposSegunTipo() {
        boolean esPressOn = "Set Press-On".equals(cmbTipo.getValue());
        cmbTalla.setDisable(!esPressOn);
        cmbLargo.setDisable(!esPressOn);
        cmbTecnica.setDisable(esPressOn);
        cmbPunta.setDisable(esPressOn);
    }

    public void initData(PedidoUnas pedido) {
        this.pedidoEnEdicion = pedido;

        txtCodigo.setText(pedido.getCodigo());
        txtCodigo.setDisable(true);
        cmbTipo.setValue(pedido.getTipoPedido());
        cmbTipo.setDisable(true);

        dpFecha.setValue(pedido.getFechaSolicitud());
        txtTono.setText(pedido.getTonoBase());
        txtDecorativos.setText(String.valueOf(pedido.getCantidadDecorativos()));
        cmbEstado.setValue(pedido.getEstado());

        txtRut.setText(pedido.getClienta().getRut());
        txtRut.setDisable(true);
        txtNombre.setText(pedido.getClienta().getNombreCompleto());
        txtTelefono.setText(pedido.getClienta().getTelefono());

        actualizarCamposSegunTipo();
        if (pedido instanceof SetPressOn sp) {
            cmbTalla.setValue(sp.getTallaSet());
            cmbLargo.setValue(sp.getLargoUna());
        } else if (pedido instanceof ManicuraEsculpida me) {
            cmbTecnica.setValue(me.getTecnicaAplicacion());
            cmbPunta.setValue(me.getFormaPunta());
        }
    }

    private int calcularPrecioTotal(String tipo, int decorativos, String largo, String tecnica) {
        if ("Set Press-On".equals(tipo)) {
            int extra = ("Largo".equals(largo) || "XL".equals(largo)) ? 3000 : 0;
            return 15000 + (decorativos * 1500) + extra;
        } else {
            int extra = ("Polygel".equals(tecnica) || "Soft gel".equals(tecnica)) ? 4000 : 0;
            return 22000 + (decorativos * 1500) + extra;
        }
    }

    @FXML
    private void guardarPedido() {
        lblError.setText("");

        String codigo = txtCodigo.getText().trim().toUpperCase();
        String tipo = cmbTipo.getValue();
        LocalDate fecha = dpFecha.getValue();
        String tono = txtTono.getText().trim();
        String estado = cmbEstado.getValue();

        String rut = txtRut.getText().trim();
        String nombre = txtNombre.getText().trim();
        String telefono = txtTelefono.getText().trim();

        if (!codigo.matches("^UN-\\d{4}$")) {
            lblError.setText("El código debe tener formato UN-0000 (ej: UN-1001).");
            return;
        }
        if (tipo == null || fecha == null || tono.isEmpty() || estado == null ||
                rut.isEmpty() || nombre.isEmpty() || telefono.isEmpty()) {
            lblError.setText("Todos los campos generales y de la clienta son obligatorios.");
            return;
        }
        if (fecha.isAfter(LocalDate.now())) {
            lblError.setText("La fecha de solicitud no puede ser posterior a hoy.");
            return;
        }
        if (!telefono.matches("^\\d{9}$")) {
            lblError.setText("El teléfono debe tener exactamente 9 dígitos numéricos.");
            return;
        }

        int decorativos;
        try {
            decorativos = Integer.parseInt(txtDecorativos.getText().trim());
            if (decorativos < 0 || decorativos > 5) {
                lblError.setText("La cantidad de decorativos debe estar entre 0 y 5.");
                return;
            }
        } catch (NumberFormatException e) {
            lblError.setText("Ingresa un número válido en cantidad de decorativos.");
            return;
        }

        String talla = cmbTalla.getValue();
        String largo = cmbLargo.getValue();
        String tecnica = cmbTecnica.getValue();
        String punta = cmbPunta.getValue();

        if ("Set Press-On".equals(tipo) && (talla == null || largo == null)) {
            lblError.setText("Debes seleccionar Talla y Largo para un Set Press-On.");
            return;
        }
        if ("Manicura Esculpida".equals(tipo) && (tecnica == null || punta == null)) {
            lblError.setText("Debes seleccionar Técnica y Forma de Punta para Manicura Esculpida.");
            return;
        }

        if (pedidoEnEdicion == null) {
            if (repository.existeCodigo(codigo)) {
                lblError.setText("Ya existe un pedido registrado con el código " + codigo + ".");
                return;
            }
            if (repository.contarPedidosPorClienta(rut) >= 4) {
                lblError.setText("Regla R2: La clienta ya alcanzó el máximo de 4 pedidos registrados.");
                return;
            }
        }

        if (!"Entregado".equals(estado)) {
            int activos = repository.contarActivosPorTipo(tipo);
            boolean contabaAntes = pedidoEnEdicion != null && !"Entregado".equals(pedidoEnEdicion.getEstado());
            if (!contabaAntes) {
                if ("Set Press-On".equals(tipo) && activos >= 15) {
                    lblError.setText("Regla R3: Se alcanzó el máximo de 15 Sets Press-On activos.");
                    return;
                }
                if ("Manicura Esculpida".equals(tipo) && activos >= 8) {
                    lblError.setText("Regla R3: Se alcanzó el máximo de 8 Manicuras Esculpidas activas.");
                    return;
                }
            }
        }

        Clienta clienta = new Clienta(rut, nombre, telefono);
        int precioTotal = calcularPrecioTotal(tipo, decorativos, largo, tecnica);

        PedidoUnas pedido;
        if ("Set Press-On".equals(tipo)) {
            pedido = new SetPressOn(codigo, fecha, tono, decorativos, estado, clienta, precioTotal, talla, largo);
        } else {
            pedido = new ManicuraEsculpida(codigo, fecha, tono, decorativos, estado, clienta, precioTotal, tecnica, punta);
        }

        if (pedidoEnEdicion == null) {
            repository.agregar(pedido);
        } else {
            repository.actualizar(pedido);
        }
        AppNavigator.showView("lista-view.fxml", "Gestión de Pedidos - Uñas Mágicas");
    }

    @FXML
    private void volver() {
        AppNavigator.showView("lista-view.fxml", "Gestión de Pedidos - Uñas Mágicas");
    }
}
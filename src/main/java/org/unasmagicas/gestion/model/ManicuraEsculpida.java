package org.unasmagicas.gestion.model;

import java.time.LocalDate;

public class ManicuraEsculpida extends PedidoUnas {
    private String tecnicaAplicacion;
    private String formaPunta;

    public ManicuraEsculpida(String codigo, LocalDate fechaSolicitud, String tonoBase,
                             int cantidadDecorativos, String estado, Clienta clienta,
                             int precioTotal, String tecnicaAplicacion, String formaPunta) {
        super(codigo, fechaSolicitud, tonoBase, cantidadDecorativos, estado, clienta, precioTotal);
        this.tecnicaAplicacion = tecnicaAplicacion;
        this.formaPunta = formaPunta;
    }

    @Override
    public String getTipoPedido() {
        return "Manicura Esculpida";
    }

    public String getTecnicaAplicacion() { return tecnicaAplicacion; }
    public void setTecnicaAplicacion(String tecnicaAplicacion) { this.tecnicaAplicacion = tecnicaAplicacion; }

    public String getFormaPunta() { return formaPunta; }
    public void setFormaPunta(String formaPunta) { this.formaPunta = formaPunta; }
}
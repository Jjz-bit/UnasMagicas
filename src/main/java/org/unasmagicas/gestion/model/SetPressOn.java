package org.unasmagicas.gestion.model;

import java.time.LocalDate;

public class SetPressOn extends PedidoUnas {
    private String tallaSet;
    private String largoUna;

    public SetPressOn(String codigo, LocalDate fechaSolicitud, String tonoBase,
                      int cantidadDecorativos, String estado, Clienta clienta,
                      int precioTotal, String tallaSet, String largoUna) {
        super(codigo, fechaSolicitud, tonoBase, cantidadDecorativos, estado, clienta, precioTotal);
        this.tallaSet = tallaSet;
        this.largoUna = largoUna;
    }

    @Override
    public String getTipoPedido() {
        return "Set Press-On";
    }

    public String getTallaSet() { return tallaSet; }
    public void setTallaSet(String tallaSet) { this.tallaSet = tallaSet; }

    public String getLargoUna() { return largoUna; }
    public void setLargoUna(String largoUna) { this.largoUna = largoUna; }
}
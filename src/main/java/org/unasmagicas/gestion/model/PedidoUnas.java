package org.unasmagicas.gestion.model;

import java.time.LocalDate;

public abstract class PedidoUnas implements Preparable {
    private String codigo;
    private LocalDate fechaSolicitud;
    private String tonoBase;
    private int cantidadDecorativos;
    private String estado;
    private Clienta clienta;
    private int precioTotal;

    public PedidoUnas(String codigo, LocalDate fechaSolicitud, String tonoBase,
                      int cantidadDecorativos, String estado, Clienta clienta, int precioTotal) {
        this.codigo = codigo;
        this.fechaSolicitud = fechaSolicitud;
        this.tonoBase = tonoBase;
        this.cantidadDecorativos = cantidadDecorativos;
        this.estado = estado;
        this.clienta = clienta;
        this.precioTotal = precioTotal;
    }

    public String getNombreClienta() {
        return clienta != null ? clienta.getNombreCompleto() + " (" + clienta.getRut() + ")" : "";
    }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public LocalDate getFechaSolicitud() { return fechaSolicitud; }
    public void setFechaSolicitud(LocalDate fechaSolicitud) { this.fechaSolicitud = fechaSolicitud; }

    public String getTonoBase() { return tonoBase; }
    public void setTonoBase(String tonoBase) { this.tonoBase = tonoBase; }

    public int getCantidadDecorativos() { return cantidadDecorativos; }
    public void setCantidadDecorativos(int cantidadDecorativos) { this.cantidadDecorativos = cantidadDecorativos; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public Clienta getClienta() { return clienta; }
    public void setClienta(Clienta clienta) { this.clienta = clienta; }

    public int getPrecioTotal() { return precioTotal; }
    public void setPrecioTotal(int precioTotal) { this.precioTotal = precioTotal; }
}
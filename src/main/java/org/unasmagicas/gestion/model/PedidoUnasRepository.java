package org.unasmagicas.gestion.model;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.sql.*;

public class PedidoUnasRepository {
    private static final PedidoUnasRepository instancia = new PedidoUnasRepository();
    private final ObservableList<PedidoUnas> pedidos = FXCollections.observableArrayList();

    private PedidoUnasRepository() {}

    public static PedidoUnasRepository getInstancia() {
        return instancia;
    }

    public ObservableList<PedidoUnas> getPedidos() {
        pedidos.clear();
        String sql = "SELECT p.*, c.nombre_completo, c.telefono FROM pedido_unas p " +
                "INNER JOIN clienta c ON p.rut_clienta = c.rut ORDER BY p.fecha_solicitud DESC";

        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                Clienta clienta = new Clienta(
                        rs.getString("rut_clienta"),
                        rs.getString("nombre_completo"),
                        rs.getString("telefono")
                );

                int decorativos = rs.getInt("cantidad_decorativos");
                String tipo = rs.getString("tipo_pedido");

                if ("Set Press-On".equalsIgnoreCase(tipo)) {
                    String largo = rs.getString("largo_una");
                    int total = 15000 + (decorativos * 1500) + (("Largo".equalsIgnoreCase(largo) || "XL".equalsIgnoreCase(largo)) ? 3000 : 0);
                    pedidos.add(new SetPressOn(
                            rs.getString("codigo"),
                            rs.getDate("fecha_solicitud").toLocalDate(),
                            rs.getString("tono_base"),
                            decorativos,
                            rs.getString("estado"),
                            clienta,
                            total,
                            rs.getString("talla_set"),
                            largo
                    ));
                } else {
                    String tecnica = rs.getString("tecnica_aplicacion");
                    int total = 22000 + (decorativos * 1500) + (("Polygel".equalsIgnoreCase(tecnica) || "Soft gel".equalsIgnoreCase(tecnica)) ? 4000 : 0);
                    pedidos.add(new ManicuraEsculpida(
                            rs.getString("codigo"),
                            rs.getDate("fecha_solicitud").toLocalDate(),
                            rs.getString("tono_base"),
                            decorativos,
                            rs.getString("estado"),
                            clienta,
                            total,
                            tecnica,
                            rs.getString("forma_punta")
                    ));
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return pedidos;
    }

    public void agregar(PedidoUnas pedido) {
        String sqlClienta = "INSERT INTO clienta (rut, nombre_completo, telefono) VALUES (?, ?, ?) " +
                "ON DUPLICATE KEY UPDATE nombre_completo = VALUES(nombre_completo), telefono = VALUES(telefono)";
        String sqlPedido = "INSERT INTO pedido_unas (codigo, tipo_pedido, fecha_solicitud, tono_base, " +
                "cantidad_decorativos, estado, rut_clienta, talla_set, largo_una, " +
                "tecnica_aplicacion, forma_punta) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = Conexion.getConexion()) {
            try (PreparedStatement stmtC = conn.prepareStatement(sqlClienta)) {
                stmtC.setString(1, pedido.getClienta().getRut());
                stmtC.setString(2, pedido.getClienta().getNombreCompleto());
                stmtC.setString(3, pedido.getClienta().getTelefono());
                stmtC.executeUpdate();
            }

            try (PreparedStatement stmtP = conn.prepareStatement(sqlPedido)) {
                stmtP.setString(1, pedido.getCodigo());
                stmtP.setString(2, pedido.getTipoPedido());
                stmtP.setDate(3, Date.valueOf(pedido.getFechaSolicitud()));
                stmtP.setString(4, pedido.getTonoBase());
                stmtP.setInt(5, pedido.getCantidadDecorativos());
                stmtP.setString(6, pedido.getEstado());
                stmtP.setString(7, pedido.getClienta().getRut());

                if (pedido instanceof SetPressOn sp) {
                    stmtP.setString(8, sp.getTallaSet());
                    stmtP.setString(9, sp.getLargoUna());
                    stmtP.setNull(10, Types.VARCHAR);
                    stmtP.setNull(11, Types.VARCHAR);
                } else if (pedido instanceof ManicuraEsculpida me) {
                    stmtP.setNull(8, Types.VARCHAR);
                    stmtP.setNull(9, Types.VARCHAR);
                    stmtP.setString(10, me.getTecnicaAplicacion());
                    stmtP.setString(11, me.getFormaPunta());
                }
                stmtP.executeUpdate();
            }
            pedidos.add(pedido);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void actualizar(PedidoUnas pedidoEditado) {
        String sqlClienta = "UPDATE clienta SET nombre_completo = ?, telefono = ? WHERE rut = ?";
        String sqlPedido = "UPDATE pedido_unas SET tipo_pedido = ?, fecha_solicitud = ?, tono_base = ?, " +
                "cantidad_decorativos = ?, estado = ?, rut_clienta = ?, talla_set = ?, " +
                "largo_una = ?, tecnica_aplicacion = ?, forma_punta = ? WHERE codigo = ?";

        try (Connection conn = Conexion.getConexion()) {
            try (PreparedStatement stmtC = conn.prepareStatement(sqlClienta)) {
                stmtC.setString(1, pedidoEditado.getClienta().getNombreCompleto());
                stmtC.setString(2, pedidoEditado.getClienta().getTelefono());
                stmtC.setString(3, pedidoEditado.getClienta().getRut());
                stmtC.executeUpdate();
            }

            try (PreparedStatement stmtP = conn.prepareStatement(sqlPedido)) {
                stmtP.setString(1, pedidoEditado.getTipoPedido());
                stmtP.setDate(2, Date.valueOf(pedidoEditado.getFechaSolicitud()));
                stmtP.setString(3, pedidoEditado.getTonoBase());
                stmtP.setInt(4, pedidoEditado.getCantidadDecorativos());
                stmtP.setString(5, pedidoEditado.getEstado());
                stmtP.setString(6, pedidoEditado.getClienta().getRut());

                if (pedidoEditado instanceof SetPressOn sp) {
                    stmtP.setString(7, sp.getTallaSet());
                    stmtP.setString(8, sp.getLargoUna());
                    stmtP.setNull(9, Types.VARCHAR);
                    stmtP.setNull(10, Types.VARCHAR);
                } else if (pedidoEditado instanceof ManicuraEsculpida me) {
                    stmtP.setNull(7, Types.VARCHAR);
                    stmtP.setNull(8, Types.VARCHAR);
                    stmtP.setString(9, me.getTecnicaAplicacion());
                    stmtP.setString(10, me.getFormaPunta());
                }
                stmtP.setString(11, pedidoEditado.getCodigo());
                stmtP.executeUpdate();
            }
            getPedidos();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void eliminar(PedidoUnas pedido) {
        String sql = "DELETE FROM pedido_unas WHERE codigo = ?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, pedido.getCodigo());
            stmt.executeUpdate();
            pedidos.remove(pedido);
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
// clave primaria unica
    public boolean existeCodigo(String codigo) {
        String sql = "SELECT COUNT(*) FROM pedido_unas WHERE codigo = ?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, codigo);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() && rs.getInt(1) > 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
//regla de negocio R2
    public int contarPedidosPorClienta(String rut) {
        String sql = "SELECT COUNT(*) FROM pedido_unas WHERE rut_clienta = ?";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, rut);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
    //regla de negocio R3
    public int contarActivosPorTipo(String tipoPedido) {
        String sql = "SELECT COUNT(*) FROM pedido_unas WHERE tipo_pedido = ? AND estado <> 'Entregado'";
        try (Connection conn = Conexion.getConexion();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, tipoPedido);
            try (ResultSet rs = stmt.executeQuery()) {
                return rs.next() ? rs.getInt(1) : 0;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }
}
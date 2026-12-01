package Polizas.MetodoPago;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** DAO alineado con metodo_pago(id_metodo_pago, nombre_metodo). */
public class MetodoPagoModelo {
    public List<MetodoPago> listar() throws SQLException {
        String sql = "SELECT id_metodo_pago, nombre_metodo FROM metodo_pago ORDER BY id_metodo_pago";
        List<MetodoPago> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(new MetodoPago(rs.getInt("id_metodo_pago"), rs.getString("nombre_metodo")));
        }
        return lista;
    }

    public boolean existeNombre(String nombre, int exceptId) throws SQLException {
        String sql = "SELECT COUNT(*) FROM metodo_pago WHERE nombre_metodo = ? AND id_metodo_pago <> ?";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, nombre);
            ps.setInt(2, exceptId);
            try (ResultSet rs = ps.executeQuery()) { rs.next(); return rs.getInt(1) > 0; }
        }
    }

    public void insertar(MetodoPago m) throws SQLException {
        String sql = "INSERT INTO metodo_pago (nombre_metodo) VALUES (?)";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.executeUpdate();
        }
    }

    public void actualizar(MetodoPago m) throws SQLException {
        String sql = "UPDATE metodo_pago SET nombre_metodo=? WHERE id_metodo_pago=?";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, m.getNombre());
            ps.setInt(2, m.getIdMetodoPago());
            if (ps.executeUpdate() == 0) throw new SQLException("No se modificó el método o sus datos no cambiaron.");
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement("DELETE FROM metodo_pago WHERE id_metodo_pago=?")) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) throw new SQLException("No se encontró el método de pago.");
        }
    }
}

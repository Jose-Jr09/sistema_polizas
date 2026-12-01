package Polizas.Agente;

import Polizas.General.Conexion;
import Polizas.General.OpcionCatalogo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** DAO para la tabla agente_venta. */
public class AgenteModelo {
    public List<OpcionCatalogo> listarDespachos() throws SQLException {
        List<OpcionCatalogo> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement("SELECT id_despacho, nombre FROM despacho ORDER BY nombre");
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(new OpcionCatalogo(rs.getInt("id_despacho"), rs.getString("nombre")));
        }
        return lista;
    }

    public List<Agente> listar() throws SQLException {
        String sql = "SELECT a.id_agente, a.id_despacho, a.nombre, a.telefono, a.email, "
            + "d.nombre AS despacho FROM agente_venta a "
            + "JOIN despacho d ON d.id_despacho = a.id_despacho ORDER BY a.id_agente";
        List<Agente> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Agente a = new Agente();
                a.setIdAgente(rs.getInt("id_agente"));
                a.setIdDespacho(rs.getInt("id_despacho"));
                a.setNombre(rs.getString("nombre"));
                a.setTelefono(rs.getString("telefono"));
                a.setEmail(rs.getString("email"));
                a.setNombreDespacho(rs.getString("despacho"));
                lista.add(a);
            }
        }
        return lista;
    }

    public void insertar(Agente a) throws SQLException {
        String sql = "INSERT INTO agente_venta (id_despacho, nombre, telefono, email) VALUES (?,?,?,?)";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, a.getIdDespacho());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getTelefono());
            ps.setString(4, a.getEmail());
            ps.executeUpdate();
        }
    }

    public void actualizar(Agente a) throws SQLException {
        String sql = "UPDATE agente_venta SET id_despacho=?, nombre=?, telefono=?, email=? WHERE id_agente=?";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, a.getIdDespacho());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getTelefono());
            ps.setString(4, a.getEmail());
            ps.setInt(5, a.getIdAgente());
            if (ps.executeUpdate() == 0) throw new SQLException("No se modificó el agente o sus datos no cambiaron.");
        }
    }

    public void eliminar(int id) throws SQLException {
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement("DELETE FROM agente_venta WHERE id_agente=?")) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) throw new SQLException("No se encontró el agente.");
        }
    }
}

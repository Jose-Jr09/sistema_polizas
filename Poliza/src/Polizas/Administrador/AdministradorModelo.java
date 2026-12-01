package Polizas.Administrador;

import Polizas.General.Conexion;
import Polizas.General.OpcionCatalogo;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/** DAO: solo acceso a datos, sin botones ni reglas de formulario. */
public class AdministradorModelo {
    public List<OpcionCatalogo> listarDespachos() throws SQLException {
        List<OpcionCatalogo> resultado = new ArrayList<>();
        String sql = "SELECT id_despacho, nombre FROM despacho ORDER BY nombre, id_despacho";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                resultado.add(new OpcionCatalogo(rs.getInt("id_despacho"), rs.getString("nombre")));
            }
        }
        return resultado;
    }

    public List<Administrador> listar() throws SQLException {
        List<Administrador> resultado = new ArrayList<>();
        String sql = "SELECT a.id_admin, a.id_despacho, a.nombre, a.telefono, a.email, "
                + "d.nombre AS nombre_despacho FROM administrador a "
                + "JOIN despacho d ON d.id_despacho = a.id_despacho "
                + "ORDER BY a.id_admin";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Administrador a = new Administrador();
                a.setIdAdmin(rs.getInt("id_admin"));
                a.setIdDespacho(rs.getInt("id_despacho"));
                a.setNombre(rs.getString("nombre"));
                a.setTelefono(rs.getString("telefono"));
                a.setEmail(rs.getString("email"));
                a.setNombreDespacho(rs.getString("nombre_despacho"));
                resultado.add(a);
            }
        }
        return resultado;
    }

    public void insertar(Administrador a) throws SQLException {
        String sql = "INSERT INTO administrador (id_despacho, nombre, telefono, email) VALUES (?, ?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, a.getIdDespacho());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getTelefono());
            ps.setString(4, a.getEmail());
            if (ps.executeUpdate() != 1) throw new SQLException("No se pudo insertar el administrador.");
        }
    }

    public void actualizar(Administrador a) throws SQLException {
        String sql = "UPDATE administrador SET id_despacho=?, nombre=?, telefono=?, email=? WHERE id_admin=?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, a.getIdDespacho());
            ps.setString(2, a.getNombre());
            ps.setString(3, a.getTelefono());
            ps.setString(4, a.getEmail());
            ps.setInt(5, a.getIdAdmin());
            if (ps.executeUpdate() != 1) throw new SQLException("Administrador no encontrado o datos sin cambios.");
        }
    }

    public void eliminar(int idAdmin) throws SQLException {
        String sql = "DELETE FROM administrador WHERE id_admin=?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idAdmin);
            if (ps.executeUpdate() != 1) throw new SQLException("Administrador no encontrado.");
        }
    }
}

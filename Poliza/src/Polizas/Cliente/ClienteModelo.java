package Polizas.Cliente;

import Polizas.General.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

/** Acceso a datos (DAO) para la tabla cliente. */
public class ClienteModelo {

    public ArrayList<Cliente> listar() throws SQLException {
        ArrayList<Cliente> lista = new ArrayList<>();
        String sql = "SELECT id_cliente, nombre, apellido_paterno, apellido_materno, "
                   + "numero_ine, telefono, email, activo "
                   + "FROM cliente WHERE activo = 1 ORDER BY id_cliente";

        try (Connection con = obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cliente c = new Cliente();
                c.setIdCliente(rs.getInt("id_cliente"));
                c.setNombre(rs.getString("nombre"));
                c.setApellidoPaterno(rs.getString("apellido_paterno"));
                c.setApellidoMaterno(rs.getString("apellido_materno"));
                c.setNumeroIne(rs.getString("numero_ine"));
                c.setTelefono(rs.getString("telefono"));
                c.setEmail(rs.getString("email"));
                c.setActivo(rs.getBoolean("activo"));
                lista.add(c);
            }
        }
        return lista;
    }

    public void insertar(Cliente c) throws SQLException {
        String sql = "INSERT INTO cliente (nombre, apellido_paterno, apellido_materno, "
                   + "numero_ine, telefono, email) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellidoPaterno());
            ps.setString(3, c.getApellidoMaterno());
            ps.setString(4, c.getNumeroIne());
            ps.setString(5, c.getTelefono());
            ps.setString(6, c.getEmail());
            ps.executeUpdate();
        }
    }

    public boolean actualizar(Cliente c) throws SQLException {
        String sql = "UPDATE cliente SET nombre = ?, apellido_paterno = ?, "
                   + "apellido_materno = ?, numero_ine = ?, telefono = ?, email = ? "
                   + "WHERE id_cliente = ? AND activo = 1";
        try (Connection con = obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNombre());
            ps.setString(2, c.getApellidoPaterno());
            ps.setString(3, c.getApellidoMaterno());
            ps.setString(4, c.getNumeroIne());
            ps.setString(5, c.getTelefono());
            ps.setString(6, c.getEmail());
            ps.setInt(7, c.getIdCliente());
            // En MariaDB, un UPDATE sin cambios puede devolver 0 filas afectadas.
            // Ese caso no debe interpretarse como un cliente inexistente.
            int filas = ps.executeUpdate();
            return filas > 0 || existeActivo(c.getIdCliente());
        }
    }

    private boolean existeActivo(int idCliente) throws SQLException {
        String sql = "SELECT 1 FROM cliente WHERE id_cliente = ? AND activo = 1";
        try (Connection con = obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    /** Baja lógica: conserva pólizas e historial relacionados. */
    public boolean eliminar(int idCliente) throws SQLException {
        String sql = "UPDATE cliente SET activo = 0 WHERE id_cliente = ? AND activo = 1";
        try (Connection con = obtenerConexion();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idCliente);
            return ps.executeUpdate() > 0;
        }
    }

    private Connection obtenerConexion() throws SQLException {
        Connection con = Conexion.conectar();
        if (con == null) {
            throw new SQLException("No fue posible establecer conexión con MariaDB.");
        }
        return con;
    }
}

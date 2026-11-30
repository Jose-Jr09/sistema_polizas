
package Polizas.Cliente;

import Polizas.General.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ClienteModelo {

    // CONSULTAR TODOS LOS CLIENTES
    public ArrayList<Cliente> listar() throws SQLException {

        ArrayList<Cliente> lista = new ArrayList<>();

        String sql = "SELECT * FROM cliente ORDER BY id_cliente";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Cliente cliente = new Cliente();

                cliente.setIdCliente(rs.getInt("id_cliente"));
                cliente.setNombre(rs.getString("nombre"));
                cliente.setApellidos(rs.getString("apellidos"));
                cliente.setTelefono(rs.getString("telefono"));
                cliente.setCorreo(rs.getString("correo"));

                int domicilio = rs.getInt("id_domicilio");

                if (rs.wasNull()) {
                    cliente.setIdDomicilio(null);
                } else {
                    cliente.setIdDomicilio(domicilio);
                }

                lista.add(cliente);
            }
        }

        return lista;
    }

    // REGISTRAR CLIENTE
    public void insertar(Cliente cliente) throws SQLException {

        String sql = "INSERT INTO cliente "
                + "(nombre, apellidos, telefono, correo, id_domicilio) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());

            if (cliente.getIdDomicilio() == null) {
                ps.setNull(5, java.sql.Types.INTEGER);
            } else {
                ps.setInt(5, cliente.getIdDomicilio());
            }

            ps.executeUpdate();
        }
    }

    // ACTUALIZAR CLIENTE
    public void actualizar(Cliente cliente) throws SQLException {

        String sql = "UPDATE cliente SET "
                + "nombre = ?, "
                + "apellidos = ?, "
                + "telefono = ?, "
                + "correo = ?, "
                + "id_domicilio = ? "
                + "WHERE id_cliente = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, cliente.getNombre());
            ps.setString(2, cliente.getApellidos());
            ps.setString(3, cliente.getTelefono());
            ps.setString(4, cliente.getCorreo());

            if (cliente.getIdDomicilio() == null) {
                ps.setNull(5, java.sql.Types.INTEGER);
            } else {
                ps.setInt(5, cliente.getIdDomicilio());
            }

            ps.setInt(6, cliente.getIdCliente());

            ps.executeUpdate();
        }
    }

    // ELIMINAR CLIENTE
    public void eliminar(int idCliente) throws SQLException {

        String sql = "DELETE FROM cliente WHERE id_cliente = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idCliente);
            ps.executeUpdate();
        }
    }
}

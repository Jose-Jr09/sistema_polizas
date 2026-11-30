
package Polizas.MetodoPago;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MetodoPagoModelo {

    public List<MetodoPago> listar() throws SQLException {

        List<MetodoPago> lista = new ArrayList<>();

        String sql = "SELECT * FROM metodo_pago ORDER BY id_metodo_pago";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                MetodoPago metodo = new MetodoPago();

                metodo.setIdMetodoPago(rs.getInt("id_metodo_pago"));
                metodo.setNombre(rs.getString("nombre"));

                lista.add(metodo);
            }
        }

        return lista;
    }

    public void insertar(MetodoPago metodo) throws SQLException {

        String sql = "INSERT INTO metodo_pago (nombre) VALUES (?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, metodo.getNombre());
            ps.executeUpdate();
        }
    }

    public void actualizar(MetodoPago metodo) throws SQLException {

        String sql = "UPDATE metodo_pago SET nombre = ? "
                   + "WHERE id_metodo_pago = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, metodo.getNombre());
            ps.setInt(2, metodo.getIdMetodoPago());

            ps.executeUpdate();
        }
    }

    public void eliminar(int id) throws SQLException {

        String sql = "DELETE FROM metodo_pago WHERE id_metodo_pago = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);
            ps.executeUpdate();
        }
    }
}

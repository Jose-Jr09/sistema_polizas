
package Polizas.TipoVehiculo;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TipoVehiculoModelo {

    public List<TipoVehiculo> listar() throws SQLException {
        List<TipoVehiculo> tipos = new ArrayList<>();

        String sql = "SELECT id_tipo AS id_tipo_vehiculo, "
           + "tipo AS nombre FROM tipo_vehiculo "
           + "ORDER BY id_tipo";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    tipos.add(new TipoVehiculo(
                        rs.getInt("id_tipo_vehiculo"),
                        rs.getString("nombre")
                    ));
                }
            }
        }

        return tipos;
    }

    public void insertar(TipoVehiculo tipo) throws SQLException {
        String sql = "INSERT INTO tipo_vehiculo (tipo) VALUES (?)";
        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, tipo.getNombre());
                ps.executeUpdate();
            }
        }
    }

    public void actualizar(TipoVehiculo tipo) throws SQLException {
        String sql = "UPDATE tipo_vehiculo SET tipo = ? WHERE id_tipo = ?";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, tipo.getNombre());
                ps.setInt(2, tipo.getIdTipoVehiculo());
                ps.executeUpdate();
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM tipo_vehiculo WHERE id_tipo = ?";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setInt(1, id);
                ps.executeUpdate();
            }
        }
    }
}



package Polizas.Marca;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarcaModelo {

    public List<Marca> listar() throws SQLException {
        List<Marca> marcas = new ArrayList<>();

        String sql = "SELECT id_marca, marca FROM marca ORDER BY id_marca";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    marcas.add(new Marca(
                        rs.getInt("id_marca"),
                        rs.getString("marca")
                    ));
                }
            }
        }

        return marcas;
    }

    public void insertar(Marca marca) throws SQLException {
        String sql = "INSERT INTO marca (marca) VALUES (?)";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, marca.getNombre());
                ps.executeUpdate();
            }
        }
    }

    public void actualizar(Marca marca) throws SQLException {
        String sql = "UPDATE marca SET marca = ? WHERE id_marca = ?";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, marca.getNombre());
                ps.setInt(2, marca.getIdMarca());
                ps.executeUpdate();
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM marca WHERE id_marca = ?";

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

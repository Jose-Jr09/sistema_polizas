
package Polizas.Modelo;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class ModeloModelo {

    public List<Modelo> listar() throws SQLException {
        List<Modelo> modelos = new ArrayList<>();

        String sql = "SELECT * FROM modelo ORDER BY id_modelo";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    modelos.add(new Modelo(
                        rs.getInt("id_modelo"),
                        rs.getString("nombre"),
                        rs.getInt("id_marca")
                    ));
                }
            }
        }

        return modelos;
    }

    public void insertar(Modelo modelo) throws SQLException {
        String sql = "INSERT INTO modelo (nombre, id_marca) VALUES (?, ?)";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, modelo.getNombre());
                ps.setInt(2, modelo.getIdMarca());
                ps.executeUpdate();
            }
        }
    }

    public void actualizar(Modelo modelo) throws SQLException {
        String sql = "UPDATE modelo SET nombre = ?, id_marca = ? WHERE id_modelo = ?";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, modelo.getNombre());
                ps.setInt(2, modelo.getIdMarca());
                ps.setInt(3, modelo.getIdModelo());
                ps.executeUpdate();
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM modelo WHERE id_modelo = ?";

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

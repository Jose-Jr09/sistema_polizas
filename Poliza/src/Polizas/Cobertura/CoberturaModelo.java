
package Polizas.Cobertura;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CoberturaModelo {

    public List<Cobertura> listar() throws SQLException {
        List<Cobertura> lista = new ArrayList<>();

        String sql = "SELECT * FROM cobertura ORDER BY id_cobertura";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new Cobertura(
                        rs.getInt("id_cobertura"),
                        rs.getString("nombre"),
                        rs.getString("descripcion")
                    ));
                }
            }
        }

        return lista;
    }

    public void insertar(Cobertura c) throws SQLException {
        String sql = "INSERT INTO cobertura (nombre, descripcion) VALUES (?, ?)";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, c.getNombre());
                ps.setString(2, c.getDescripcion());
                ps.executeUpdate();
            }
        }
    }

    public void actualizar(Cobertura c) throws SQLException {
        String sql = "UPDATE cobertura SET nombre = ?, descripcion = ? "
                   + "WHERE id_cobertura = ?";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, c.getNombre());
                ps.setString(2, c.getDescripcion());
                ps.setInt(3, c.getIdCobertura());
                ps.executeUpdate();
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM cobertura WHERE id_cobertura = ?";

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

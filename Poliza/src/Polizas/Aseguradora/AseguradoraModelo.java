
package Polizas.Aseguradora;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AseguradoraModelo {

    public List<Aseguradora> listar() throws SQLException {
        List<Aseguradora> lista = new ArrayList<>();

        String sql = "SELECT id_compania AS id_aseguradora, "
           + "nombre, telefono FROM compania_aseguradora "
           + "ORDER BY id_compania";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new Aseguradora(
                        rs.getInt("id_aseguradora"),
                        rs.getString("nombre"),
                        rs.getString("telefono")
                    ));
                }
            }
        }

        return lista;
    }

    public void insertar(Aseguradora aseguradora) throws SQLException {
        String sql = "INSERT INTO compania_aseguradora "
           + "(nombre, telefono) VALUES (?, ?)";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, aseguradora.getNombre());
                ps.setString(2, aseguradora.getTelefono());
                ps.executeUpdate();
            }
        }
    }

    public void actualizar(Aseguradora aseguradora) throws SQLException {
        String sql = "UPDATE compania_aseguradora "
           + "SET nombre = ?, telefono = ? "
           + "WHERE id_compania = ?";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, aseguradora.getNombre());
                ps.setString(2, aseguradora.getTelefono());
                ps.setInt(3, aseguradora.getIdAseguradora());
                ps.executeUpdate();
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM compania_aseguradora "
           + "WHERE id_compania = ?";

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


package Polizas.Despacho;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DespachoModelo {

    public List<Despacho> listar() throws SQLException {
        List<Despacho> lista = new ArrayList<>();

        String sql = "SELECT * FROM despacho ORDER BY id_despacho";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new Despacho(
                        rs.getInt("id_despacho"),
                        rs.getString("nombre")
                    ));
                }
            }
        }

        return lista;
    }

    public void insertar(Despacho d) throws SQLException {
        String sql = "INSERT INTO despacho (nombre) VALUES (?)";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, d.getNombre());
                ps.executeUpdate();
            }
        }
    }

    public void actualizar(Despacho d) throws SQLException {
        String sql = "UPDATE despacho SET nombre = ? WHERE id_despacho = ?";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, d.getNombre());
                ps.setInt(2, d.getIdDespacho());
                ps.executeUpdate();
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM despacho WHERE id_despacho = ?";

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

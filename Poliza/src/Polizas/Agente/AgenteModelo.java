
package Polizas.Agente;

import Polizas.General.Conexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class AgenteModelo {

    public List<Agente> listar() throws SQLException {
        List<Agente> lista = new ArrayList<>();

        String sql = "SELECT * FROM agente_venta ORDER BY id_agente";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql);
                 ResultSet rs = ps.executeQuery()) {

                while (rs.next()) {
                    lista.add(new Agente(
                        rs.getInt("id_agente"),
                        rs.getString("nombre"),
                        rs.getString("telefono"),
                        rs.getString("correo"),
                        rs.getString("tipo_agente"),
                        rs.getInt("id_despacho")
                    ));
                }
            }
        }

        return lista;
    }

    public void insertar(Agente a) throws SQLException {
        String sql = "INSERT INTO agente "
                   + "(nombre, telefono, correo, tipo_agente, id_despacho) "
                   + "VALUES (?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, a.getNombre());
                ps.setString(2, a.getTelefono());
                ps.setString(3, a.getCorreo());
                ps.setString(4, a.getTipoAgente());
                ps.setInt(5, a.getIdDespacho());
                ps.executeUpdate();
            }
        }
    }

    public void actualizar(Agente a) throws SQLException {
        String sql = "UPDATE agente SET nombre = ?, telefono = ?, "
                   + "correo = ?, tipo_agente = ?, id_despacho = ? "
                   + "WHERE id_agente = ?";

        try (Connection con = Conexion.conectar()) {
            if (con == null) {
                throw new SQLException("No se pudo conectar a la base de datos.");
            }

            try (PreparedStatement ps = con.prepareStatement(sql)) {
                ps.setString(1, a.getNombre());
                ps.setString(2, a.getTelefono());
                ps.setString(3, a.getCorreo());
                ps.setString(4, a.getTipoAgente());
                ps.setInt(5, a.getIdDespacho());
                ps.setInt(6, a.getIdAgente());
                ps.executeUpdate();
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM agente WHERE id_agente = ?";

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

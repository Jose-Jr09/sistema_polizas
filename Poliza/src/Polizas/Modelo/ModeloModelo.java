package Polizas.Modelo;

import Polizas.General.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** DAO del catálogo MODELO, separado de la interfaz gráfica. */
public class ModeloModelo {

    public List<Modelo> listar() throws SQLException {
        List<Modelo> lista = new ArrayList<>();
        String sql = "SELECT id_modelo, modelo, anio_modelo, id_marca "
                   + "FROM modelo ORDER BY id_modelo";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new Modelo(
                    rs.getInt("id_modelo"), rs.getString("modelo"),
                    rs.getInt("anio_modelo"), rs.getInt("id_marca")
                ));
            }
        }
        return lista;
    }

    /** Las marcas se cargan desde el catálogo real, no se capturan IDs a mano. */
    public Map<Integer, String> listarMarcas() throws SQLException {
        Map<Integer, String> marcas = new LinkedHashMap<>();
        String sql = "SELECT id_marca, marca FROM marca ORDER BY marca, id_marca";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                marcas.put(rs.getInt("id_marca"), rs.getString("marca"));
            }
        }
        return marcas;
    }

    public void insertar(Modelo m) throws SQLException {
        String sql = "INSERT INTO modelo (id_marca, modelo, anio_modelo) VALUES (?, ?, ?)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, m.getIdMarca());
            ps.setString(2, m.getNombre());
            ps.setInt(3, m.getAnioModelo());
            ps.executeUpdate();
        }
    }

    public int actualizar(Modelo m) throws SQLException {
        String sql = "UPDATE modelo SET id_marca = ?, modelo = ?, anio_modelo = ? "
                   + "WHERE id_modelo = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, m.getIdMarca());
            ps.setString(2, m.getNombre());
            ps.setInt(3, m.getAnioModelo());
            ps.setInt(4, m.getIdModelo());
            return ps.executeUpdate();
        }
    }

    public int eliminar(int idModelo) throws SQLException {
        String sql = "DELETE FROM modelo WHERE id_modelo = ?";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idModelo);
            return ps.executeUpdate();
        }
    }
}

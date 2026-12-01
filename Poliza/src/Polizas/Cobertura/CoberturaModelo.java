package Polizas.Cobertura;

import Polizas.General.Conexion;
import Polizas.General.OpcionCatalogo;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/** DAO del catálogo de paquetes de cobertura. No contiene componentes Swing. */
public class CoberturaModelo {
    public List<OpcionCatalogo> listarCompanias() throws SQLException {
        String sql = "SELECT id_compania, nombre FROM compania_aseguradora ORDER BY nombre";
        List<OpcionCatalogo> lista = new ArrayList<>();
        try (Connection c = Conexion.conectar();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                lista.add(new OpcionCatalogo(rs.getInt("id_compania"), rs.getString("nombre")));
            }
        }
        return lista;
    }

    public List<Cobertura> listar() throws SQLException {
        String sql = "SELECT c.id_cobertura, c.id_compania, a.nombre AS compania, "
            + "c.nombre_paquete, c.version, c.descripcion, c.prima_base, c.vigente "
            + "FROM cobertura c JOIN compania_aseguradora a ON a.id_compania = c.id_compania "
            + "ORDER BY c.id_cobertura";
        List<Cobertura> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Cobertura cob = new Cobertura();
                cob.setIdCobertura(rs.getInt("id_cobertura"));
                cob.setIdCompania(rs.getInt("id_compania"));
                cob.setNombreCompania(rs.getString("compania"));
                cob.setNombrePaquete(rs.getString("nombre_paquete"));
                cob.setVersion(rs.getInt("version"));
                cob.setDescripcion(rs.getString("descripcion"));
                cob.setPrimaBase(rs.getBigDecimal("prima_base"));
                cob.setVigente(rs.getBoolean("vigente"));
                lista.add(cob);
            }
        }
        return lista;
    }

    public void insertar(Cobertura c) throws SQLException {
        String sql = "INSERT INTO cobertura "
            + "(id_compania, nombre_paquete, version, descripcion, prima_base, vigente) "
            + "VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getIdCompania());
            ps.setString(2, c.getNombrePaquete());
            ps.setInt(3, c.getVersion());
            ps.setString(4, c.getDescripcion());
            ps.setBigDecimal(5, c.getPrimaBase());
            ps.setBoolean(6, c.isVigente());
            ps.executeUpdate();
        }
    }

    /** Impide cambios de contenido de coberturas ya usadas en pólizas. */
    public void actualizar(Cobertura c) throws SQLException {
        String sql = "UPDATE cobertura SET id_compania=?, nombre_paquete=?, version=?, "
            + "descripcion=?, prima_base=?, vigente=? WHERE id_cobertura=? "
            + "AND NOT EXISTS (SELECT 1 FROM poliza p WHERE p.id_cobertura=?)";
        try (Connection con = Conexion.conectar(); PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, c.getIdCompania());
            ps.setString(2, c.getNombrePaquete());
            ps.setInt(3, c.getVersion());
            ps.setString(4, c.getDescripcion());
            ps.setBigDecimal(5, c.getPrimaBase());
            ps.setBoolean(6, c.isVigente());
            ps.setInt(7, c.getIdCobertura());
            ps.setInt(8, c.getIdCobertura());
            if (ps.executeUpdate() == 0) {
                throw new SQLException("No se modificó. Si el paquete ya está contratado, "
                    + "crea una nueva versión para conservar las condiciones históricas.");
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        // La FK RESTRICT de MariaDB protege las pólizas/detalles vinculados.
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(
                 "DELETE FROM cobertura WHERE id_cobertura=?")) {
            ps.setInt(1, id);
            if (ps.executeUpdate() == 0) {
                throw new SQLException("No se encontró la cobertura seleccionada.");
            }
        }
    }
}

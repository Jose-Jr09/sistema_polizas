package Polizas.Vehiculo;

import Polizas.General.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.util.ArrayList;

/** DAO para la tabla vehiculo del esquema sistema_polizas. */
public class VehiculoModelo {

    public ArrayList<Vehiculo> listar() throws SQLException {
        ArrayList<Vehiculo> lista = new ArrayList<>();
        String sql = "SELECT id_vehiculo, id_modelo, id_tipo, placa, "
                + "numero_serie, motor, uso, numero_asientos, activo "
                + "FROM vehiculo WHERE activo = 1 ORDER BY id_vehiculo";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                Vehiculo v = new Vehiculo();
                v.setIdVehiculo(rs.getInt("id_vehiculo"));
                v.setIdModelo(rs.getInt("id_modelo"));
                v.setIdTipo(rs.getInt("id_tipo"));
                v.setPlaca(rs.getString("placa"));
                v.setNumeroSerie(rs.getString("numero_serie"));
                v.setMotor(rs.getString("motor"));
                v.setUso(rs.getString("uso"));
                int asientos = rs.getInt("numero_asientos");
                v.setNumeroAsientos(rs.wasNull() ? null : asientos);
                v.setActivo(rs.getBoolean("activo"));
                lista.add(v);
            }
        }
        return lista;
    }

    public void insertar(Vehiculo v) throws SQLException {
        String sql = "INSERT INTO vehiculo "
                + "(id_modelo, id_tipo, placa, numero_serie, motor, uso, numero_asientos, activo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, 1)";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            escribirCampos(ps, v);
            if (ps.executeUpdate() != 1) {
                throw new SQLException("No se insertó el vehículo.");
            }
        }
    }

    public void actualizar(Vehiculo v) throws SQLException {
        String sql = "UPDATE vehiculo SET id_modelo = ?, id_tipo = ?, "
                + "placa = ?, numero_serie = ?, motor = ?, uso = ?, numero_asientos = ? "
                + "WHERE id_vehiculo = ? AND activo = 1";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            escribirCampos(ps, v);
            ps.setInt(8, v.getIdVehiculo());
            if (ps.executeUpdate() != 1) {
                throw new SQLException("No se actualizó el vehículo; comprueba que siga activo y que haya cambios.");
            }
        }
    }

    /** Baja lógica: mantiene el vehículo y las referencias de pólizas históricas. */
    public void eliminar(int idVehiculo) throws SQLException {
        String sql = "UPDATE vehiculo SET activo = 0 "
                + "WHERE id_vehiculo = ? AND activo = 1";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idVehiculo);
            if (ps.executeUpdate() != 1) {
                throw new SQLException("El vehículo no existe o ya estaba inactivo.");
            }
        }
    }

    private void escribirCampos(PreparedStatement ps, Vehiculo v) throws SQLException {
        ps.setInt(1, v.getIdModelo());
        ps.setInt(2, v.getIdTipo());
        setTextoOpcional(ps, 3, v.getPlaca());
        ps.setString(4, v.getNumeroSerie());
        setTextoOpcional(ps, 5, v.getMotor());
        setTextoOpcional(ps, 6, v.getUso());
        if (v.getNumeroAsientos() == null) {
            ps.setNull(7, Types.SMALLINT);
        } else {
            ps.setInt(7, v.getNumeroAsientos());
        }
    }

    private void setTextoOpcional(PreparedStatement ps, int posicion, String texto)
            throws SQLException {
        if (texto == null || texto.isEmpty()) {
            ps.setNull(posicion, Types.VARCHAR);
        } else {
            ps.setString(posicion, texto);
        }
    }
}

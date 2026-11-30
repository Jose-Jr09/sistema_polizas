
package Polizas.Poliza;

import Polizas.General.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PolizaModelo {

    // CONSULTAR PÓLIZAS
    public ArrayList<Poliza> listar() throws SQLException {

        ArrayList<Poliza> lista = new ArrayList<>();

        String sql = "SELECT * FROM poliza ORDER BY id_poliza";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Poliza poliza = new Poliza();

                poliza.setIdPoliza(rs.getInt("id_poliza"));
                poliza.setNumeroPoliza(rs.getString("numero_poliza"));
                poliza.setFechaEmision(rs.getDate("fecha_emision"));
                poliza.setFechaInicio(rs.getDate("fecha_inicio"));
                poliza.setFechaFin(rs.getDate("fecha_fin"));
                poliza.setEstado(rs.getString("estado"));
                poliza.setPrimaTotal(rs.getDouble("prima_total"));
                poliza.setIdCliente(rs.getInt("id_cliente"));
                poliza.setIdVehiculo(rs.getInt("id_vehiculo"));
                poliza.setIdAseguradora(rs.getInt("id_aseguradora"));
                poliza.setIdAgente(rs.getInt("id_agente"));

                lista.add(poliza);
            }
        }

        return lista;
    }

    // REGISTRAR PÓLIZA
    public void insertar(Poliza poliza) throws SQLException {

        String sql = "INSERT INTO poliza "
                + "(numero_poliza, fecha_emision, fecha_inicio, "
                + "fecha_fin, estado, prima_total, id_cliente, "
                + "id_vehiculo, id_aseguradora, id_agente) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, poliza.getNumeroPoliza());
            ps.setDate(2, poliza.getFechaEmision());
            ps.setDate(3, poliza.getFechaInicio());
            ps.setDate(4, poliza.getFechaFin());
            ps.setString(5, poliza.getEstado());
            ps.setDouble(6, poliza.getPrimaTotal());
            ps.setInt(7, poliza.getIdCliente());
            ps.setInt(8, poliza.getIdVehiculo());
            ps.setInt(9, poliza.getIdAseguradora());
            ps.setInt(10, poliza.getIdAgente());

            ps.executeUpdate();
        }
    }

    // ACTUALIZAR PÓLIZA
    public void actualizar(Poliza poliza) throws SQLException {

        String sql = "UPDATE poliza SET "
                + "numero_poliza = ?, "
                + "fecha_emision = ?, "
                + "fecha_inicio = ?, "
                + "fecha_fin = ?, "
                + "estado = ?, "
                + "prima_total = ?, "
                + "id_cliente = ?, "
                + "id_vehiculo = ?, "
                + "id_aseguradora = ?, "
                + "id_agente = ? "
                + "WHERE id_poliza = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, poliza.getNumeroPoliza());
            ps.setDate(2, poliza.getFechaEmision());
            ps.setDate(3, poliza.getFechaInicio());
            ps.setDate(4, poliza.getFechaFin());
            ps.setString(5, poliza.getEstado());
            ps.setDouble(6, poliza.getPrimaTotal());
            ps.setInt(7, poliza.getIdCliente());
            ps.setInt(8, poliza.getIdVehiculo());
            ps.setInt(9, poliza.getIdAseguradora());
            ps.setInt(10, poliza.getIdAgente());
            ps.setInt(11, poliza.getIdPoliza());

            ps.executeUpdate();
        }
    }

    // ELIMINAR PÓLIZA
    public void eliminar(int idPoliza) throws SQLException {

        String sql = "DELETE FROM poliza WHERE id_poliza = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idPoliza);
            ps.executeUpdate();
        }
    }
}

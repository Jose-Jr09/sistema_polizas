
package Polizas.Vehiculo;

import Polizas.General.Conexion;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class VehiculoModelo {

    // CONSULTAR VEHÍCULOS
    public ArrayList<Vehiculo> listar() throws SQLException {

        ArrayList<Vehiculo> lista = new ArrayList<>();

        String sql = "SELECT * FROM vehiculo ORDER BY id_vehiculo";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {

                Vehiculo vehiculo = new Vehiculo();

                vehiculo.setIdVehiculo(rs.getInt("id_vehiculo"));
                vehiculo.setNumeroSerie(rs.getString("numero_serie"));
                vehiculo.setPlacas(rs.getString("placas"));
                vehiculo.setAnio(rs.getInt("anio"));
                vehiculo.setUso(rs.getString("uso"));
                vehiculo.setIdCliente(rs.getInt("id_cliente"));
                vehiculo.setIdModelo(rs.getInt("id_modelo"));
                vehiculo.setIdTipoVehiculo(
                        rs.getInt("id_tipo_vehiculo")
                );

                lista.add(vehiculo);
            }
        }

        return lista;
    }

    // REGISTRAR VEHÍCULO
    public void insertar(Vehiculo vehiculo) throws SQLException {

        String sql = "INSERT INTO vehiculo "
                + "(numero_serie, placas, anio, uso, "
                + "id_cliente, id_modelo, id_tipo_vehiculo) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getNumeroSerie());
            ps.setString(2, vehiculo.getPlacas());
            ps.setInt(3, vehiculo.getAnio());
            ps.setString(4, vehiculo.getUso());
            ps.setInt(5, vehiculo.getIdCliente());
            ps.setInt(6, vehiculo.getIdModelo());
            ps.setInt(7, vehiculo.getIdTipoVehiculo());

            ps.executeUpdate();
        }
    }

    // ACTUALIZAR VEHÍCULO
    public void actualizar(Vehiculo vehiculo) throws SQLException {

        String sql = "UPDATE vehiculo SET "
                + "numero_serie = ?, "
                + "placas = ?, "
                + "anio = ?, "
                + "uso = ?, "
                + "id_cliente = ?, "
                + "id_modelo = ?, "
                + "id_tipo_vehiculo = ? "
                + "WHERE id_vehiculo = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setString(1, vehiculo.getNumeroSerie());
            ps.setString(2, vehiculo.getPlacas());
            ps.setInt(3, vehiculo.getAnio());
            ps.setString(4, vehiculo.getUso());
            ps.setInt(5, vehiculo.getIdCliente());
            ps.setInt(6, vehiculo.getIdModelo());
            ps.setInt(7, vehiculo.getIdTipoVehiculo());
            ps.setInt(8, vehiculo.getIdVehiculo());

            ps.executeUpdate();
        }
    }

    // ELIMINAR VEHÍCULO
    public void eliminar(int idVehiculo) throws SQLException {

        String sql = "DELETE FROM vehiculo WHERE id_vehiculo = ?";

        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, idVehiculo);
            ps.executeUpdate();
        }
    }
}


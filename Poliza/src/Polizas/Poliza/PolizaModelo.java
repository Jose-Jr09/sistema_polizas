package Polizas.Poliza;

import Polizas.General.Conexion;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Types;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/** DAO: encapsula SELECT/INSERT/UPDATE, sin validaciones de negocio ni mensajes Swing. */
public class PolizaModelo {

    public List<Poliza> listar() throws SQLException {
        String sql = "SELECT id_poliza, id_cliente, id_vehiculo, id_despacho, id_cobertura, "
                + "id_agente, id_admin, numero_poliza, fecha_emision, fecha_inicio, "
                + "fecha_fin, prima, estatus FROM poliza ORDER BY id_poliza DESC";
        List<Poliza> resultado = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                resultado.add(leer(rs));
            }
        }
        return resultado;
    }

    public Poliza buscarPorId(Connection con, int id) throws SQLException {
        String sql = "SELECT id_poliza, id_cliente, id_vehiculo, id_despacho, id_cobertura, "
                + "id_agente, id_admin, numero_poliza, fecha_emision, fecha_inicio, "
                + "fecha_fin, prima, estatus FROM poliza WHERE id_poliza = ? FOR UPDATE";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next() ? leer(rs) : null;
            }
        }
    }

    private Poliza leer(ResultSet rs) throws SQLException {
        Poliza p = new Poliza();
        p.setIdPoliza(rs.getInt("id_poliza"));
        p.setIdCliente(rs.getInt("id_cliente"));
        p.setIdVehiculo(rs.getInt("id_vehiculo"));
        p.setIdDespacho(rs.getInt("id_despacho"));
        p.setIdCobertura(rs.getInt("id_cobertura"));
        p.setIdAgente(rs.getInt("id_agente"));
        p.setIdAdmin(rs.getInt("id_admin"));
        p.setNumeroPoliza(rs.getString("numero_poliza"));
        p.setFechaEmision(rs.getDate("fecha_emision").toLocalDate());
        p.setFechaInicio(rs.getDate("fecha_inicio").toLocalDate());
        p.setFechaFin(rs.getDate("fecha_fin").toLocalDate());
        p.setPrima(rs.getBigDecimal("prima"));
        p.setEstatus(rs.getString("estatus"));
        return p;
    }

    public void insertar(Connection con, Poliza p) throws SQLException {
        String sql = "INSERT INTO poliza (numero_poliza, fecha_emision, fecha_inicio, fecha_fin, "
                + "estatus, prima, id_cliente, id_vehiculo, id_despacho, id_cobertura, id_agente, id_admin) "
                + "VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            escribir(ps, p);
            if (ps.executeUpdate() != 1) throw new SQLException("No se registró la póliza.");
        }
    }

    public void actualizar(Connection con, Poliza p) throws SQLException {
        String sql = "UPDATE poliza SET numero_poliza=?, fecha_emision=?, fecha_inicio=?, "
                + "fecha_fin=?, estatus=?, prima=?, id_cliente=?, id_vehiculo=?, id_despacho=?, "
                + "id_cobertura=?, id_agente=?, id_admin=? WHERE id_poliza=? AND estatus <> 'CANCELADA'";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            escribir(ps, p);
            ps.setInt(13, p.getIdPoliza());
            if (ps.executeUpdate() != 1) {
                throw new SQLException("No fue posible actualizar la póliza. Comprueba que no esté cancelada.");
            }
        }
    }

    /** DELETE físico; los pagos relacionados bloquearán la operación mediante FK. */
    public void eliminar(Connection con, int id) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(
                "DELETE FROM poliza WHERE id_poliza=?")) {
            ps.setInt(1, id);
            if (ps.executeUpdate() != 1) throw new SQLException("La póliza no existe o ya se eliminó.");
        }
    }

    private void escribir(PreparedStatement ps, Poliza p) throws SQLException {
        ps.setString(1, p.getNumeroPoliza());
        ps.setDate(2, Date.valueOf(p.getFechaEmision()));
        ps.setDate(3, Date.valueOf(p.getFechaInicio()));
        ps.setDate(4, Date.valueOf(p.getFechaFin()));
        ps.setString(5, p.getEstatus());
        ps.setBigDecimal(6, p.getPrima());
        ps.setInt(7, p.getIdCliente());
        ps.setInt(8, p.getIdVehiculo());
        ps.setInt(9, p.getIdDespacho());
        ps.setInt(10, p.getIdCobertura());
        ps.setInt(11, p.getIdAgente());
        ps.setInt(12, p.getIdAdmin());
    }

    /** READ COMMITTED + bloqueo del vehículo son necesarios para RN-13. */
    public void bloquearVehiculo(Connection con, int id) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(
                "SELECT id_vehiculo, activo FROM vehiculo WHERE id_vehiculo=? FOR UPDATE")) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalArgumentException("El vehículo seleccionado no existe.");
                if (!rs.getBoolean("activo")) throw new IllegalArgumentException("El vehículo está dado de baja.");
            }
        }
    }

    public boolean hayConflictoVigencia(Connection con, Poliza p) throws SQLException {
        String sql = "SELECT id_poliza FROM poliza WHERE id_vehiculo=? "
                + "AND estatus='ACTIVA' AND fecha_inicio <= ? AND fecha_fin >= ? "
                + "AND id_poliza <> ? LIMIT 1";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, p.getIdVehiculo());
            ps.setDate(2, Date.valueOf(p.getFechaFin()));
            ps.setDate(3, Date.valueOf(p.getFechaInicio()));
            ps.setInt(4, p.getIdPoliza());
            try (ResultSet rs = ps.executeQuery()) { return rs.next(); }
        }
    }

    public void comprobarRelaciones(Connection con, Poliza p) throws SQLException {
        exigirExiste(con, "SELECT 1 FROM cliente WHERE id_cliente=? AND activo=1", p.getIdCliente(),
                "El cliente no existe o está dado de baja.");
        exigirExiste(con, "SELECT 1 FROM agente_venta WHERE id_agente=? AND id_despacho=?",
                p.getIdAgente(), p.getIdDespacho(), "El agente no pertenece al despacho.");
        exigirExiste(con, "SELECT 1 FROM administrador WHERE id_admin=? AND id_despacho=?",
                p.getIdAdmin(), p.getIdDespacho(), "El administrador no pertenece al despacho.");
        // Separar la causa exacta del rechazo: paquete o autorización comercial.
        exigirExiste(con, "SELECT 1 FROM cobertura WHERE id_cobertura=? AND vigente=1",
                p.getIdCobertura(), "La cobertura seleccionada no existe o no está vigente.");
        exigirExiste(con, "SELECT 1 FROM despacho_compania dc "
                + "JOIN cobertura c ON c.id_compania=dc.id_compania "
                + "WHERE dc.id_despacho=? AND c.id_cobertura=? AND dc.activo=1",
                p.getIdDespacho(), p.getIdCobertura(),
                "El despacho no está autorizado para distribuir la aseguradora de esta cobertura. "
                + "Revisa despacho_compania.");
    }

    private void exigirExiste(Connection con, String sql, int id, String mensaje) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalArgumentException(mensaje);
            }
        }
    }
    private void exigirExiste(Connection con, String sql, int a, int b, String mensaje) throws SQLException {
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, a);
            ps.setInt(2, b);
            try (ResultSet rs = ps.executeQuery()) {
                if (!rs.next()) throw new IllegalArgumentException(mensaje);
            }
        }
    }

    public List<Opcion> clientes() throws SQLException {
        return opciones("SELECT id_cliente AS id, CONCAT(nombre,' ',apellido_paterno) AS texto "
                + "FROM cliente WHERE activo=1 ORDER BY nombre, apellido_paterno");
    }
    public List<Opcion> vehiculos() throws SQLException {
        return opciones("SELECT v.id_vehiculo AS id, CONCAT(ma.marca,' ',mo.modelo,' ',mo.anio_modelo, "
                + "' · ',v.numero_serie) AS texto FROM vehiculo v "
                + "JOIN modelo mo ON mo.id_modelo=v.id_modelo "
                + "JOIN marca ma ON ma.id_marca=mo.id_marca "
                + "WHERE v.activo=1 ORDER BY v.id_vehiculo DESC");
    }
    public List<Opcion> despachos() throws SQLException {
        return opciones("SELECT id_despacho AS id, nombre AS texto FROM despacho ORDER BY nombre");
    }
    public List<Opcion> coberturas() throws SQLException {
        return opciones("SELECT c.id_cobertura AS id, "
                + "CONCAT(a.nombre,' · ',c.nombre_paquete,' v',c.version) AS texto "
                + "FROM cobertura c JOIN compania_aseguradora a ON a.id_compania=c.id_compania "
                + "WHERE c.vigente=1 ORDER BY a.nombre, c.nombre_paquete");
    }
    /** Solo muestra paquetes vigentes de compañías autorizadas para el despacho elegido. */
    public List<Opcion> coberturasPorDespacho(int idDespacho) throws SQLException {
        List<Opcion> lista = new ArrayList<>();
        if (idDespacho <= 0) return lista;
        String sql = "SELECT c.id_cobertura AS id, "
                + "CONCAT(a.nombre,' · ',c.nombre_paquete,' v',c.version) AS texto "
                + "FROM cobertura c "
                + "JOIN compania_aseguradora a ON a.id_compania=c.id_compania "
                + "JOIN despacho_compania dc ON dc.id_compania=c.id_compania "
                + "WHERE dc.id_despacho=? AND dc.activo=1 AND c.vigente=1 "
                + "ORDER BY a.nombre, c.nombre_paquete, c.version";
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, idDespacho);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    lista.add(new Opcion(rs.getInt("id"), rs.getString("texto")));
                }
            }
        }
        return lista;
    }

    public List<Opcion> agentes() throws SQLException {
        return opciones("SELECT id_agente AS id, CONCAT(nombre,' (despacho ',id_despacho,')') AS texto "
                + "FROM agente_venta ORDER BY nombre");
    }
    public List<Opcion> administradores() throws SQLException {
        return opciones("SELECT id_admin AS id, CONCAT(nombre,' (despacho ',id_despacho,')') AS texto "
                + "FROM administrador ORDER BY nombre");
    }
    private List<Opcion> opciones(String sql) throws SQLException {
        List<Opcion> lista = new ArrayList<>();
        try (Connection con = Conexion.conectar();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) lista.add(new Opcion(rs.getInt("id"), rs.getString("texto")));
        }
        return lista;
    }

    public static final class Opcion {
        private final int id;
        private final String texto;
        public Opcion(int id, String texto) { this.id = id; this.texto = texto; }
        public int getId() { return id; }
        @Override public String toString() { return texto; }
    }
}
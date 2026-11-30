package Polizas.Poliza;

import Polizas.General.Conexion;
import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.List;

/** Reglas del dominio y transacciones (RN-13). Sin Swing ni SQL embebido. */
public class PolizaServicio {
    private final PolizaModelo dao;
    public PolizaServicio() { this(new PolizaModelo()); }
    public PolizaServicio(PolizaModelo dao) { this.dao = dao; }
    public List<Poliza> listar() throws SQLException { return dao.listar(); }

    public void registrar(Poliza p) throws SQLException {
        validar(p);
        ejecutarTransaccion(p, false);
    }
    public void actualizar(Poliza p) throws SQLException {
        if (p == null || p.getIdPoliza() <= 0) throw new IllegalArgumentException("Selecciona una póliza válida.");
        validar(p);
        ejecutarTransaccion(p, true);
    }

    private void ejecutarTransaccion(Poliza p, boolean edicion) throws SQLException {
        try (Connection con = Conexion.conectar()) {
            con.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            con.setAutoCommit(false);
            try {
                // Serializa las activaciones/ediciones por vehículo, incluso con dos agentes.
                dao.bloquearVehiculo(con, p.getIdVehiculo());
                if (edicion) {
                    Poliza anterior = dao.buscarPorId(con, p.getIdPoliza());
                    if (anterior == null) throw new IllegalArgumentException("La póliza ya no existe.");
                    if ("CANCELADA".equals(anterior.getEstatus())) {
                        throw new IllegalArgumentException("Una póliza cancelada no puede modificarse.");
                    }
                    if (anterior.getIdVehiculo() != p.getIdVehiculo()) {
                        throw new IllegalArgumentException("No se permite cambiar de vehículo en una póliza histórica; cancela y registra una nueva.");
                    }
                }
                dao.comprobarRelaciones(con, p);
                if ("ACTIVA".equals(p.getEstatus()) && dao.hayConflictoVigencia(con, p)) {
                    throw new IllegalArgumentException("RN-13: el vehículo tiene una póliza ACTIVA con fechas superpuestas.");
                }
                if (edicion) dao.actualizar(con, p); else dao.insertar(con, p);
                con.commit();
            } catch (SQLException | RuntimeException ex) {
                try { con.rollback(); } catch (SQLException rollbackError) { ex.addSuppressed(rollbackError); }
                throw ex;
            }
        }
    }

    public void cancelar(int idPoliza) throws SQLException {
        if (idPoliza <= 0) throw new IllegalArgumentException("Selecciona una póliza válida.");
        try (Connection con = Conexion.conectar()) {
            con.setTransactionIsolation(Connection.TRANSACTION_READ_COMMITTED);
            con.setAutoCommit(false);
            try {
                // Leer id vehículo; antes del UPDATE, bloquear su fila de control.
                int idVehiculo;
                try (java.sql.PreparedStatement ps = con.prepareStatement(
                        "SELECT id_vehiculo FROM poliza WHERE id_poliza=?")) {
                    ps.setInt(1, idPoliza);
                    try (java.sql.ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new IllegalArgumentException("La póliza no existe.");
                        idVehiculo = rs.getInt(1);
                    }
                }
                // El vehículo podría estar dado de baja y la cancelación debe seguir siendo posible.
                try (java.sql.PreparedStatement ps = con.prepareStatement(
                        "SELECT id_vehiculo FROM vehiculo WHERE id_vehiculo=? FOR UPDATE")) {
                    ps.setInt(1, idVehiculo);
                    try (java.sql.ResultSet rs = ps.executeQuery()) {
                        if (!rs.next()) throw new IllegalArgumentException("No existe el vehículo relacionado.");
                    }
                }
                dao.cancelar(con, idPoliza);
                con.commit();
            } catch (SQLException | RuntimeException ex) {
                try { con.rollback(); } catch (SQLException rollbackError) { ex.addSuppressed(rollbackError); }
                throw ex;
            }
        }
    }

    public void validar(Poliza p) {
        if (p == null) throw new IllegalArgumentException("Faltan datos de la póliza.");
        if (p.getIdCliente() <= 0 || p.getIdVehiculo() <= 0 || p.getIdDespacho() <= 0 ||
            p.getIdCobertura() <= 0 || p.getIdAgente() <= 0 || p.getIdAdmin() <= 0) {
            throw new IllegalArgumentException("Selecciona cliente, vehículo, despacho, cobertura, agente y administrador.");
        }
        String numero = p.getNumeroPoliza() == null ? "" : p.getNumeroPoliza().trim();
        if (numero.isEmpty() || numero.length() > 50) throw new IllegalArgumentException("El número de póliza es obligatorio (máximo 50 caracteres).");
        p.setNumeroPoliza(numero);
        if (p.getFechaEmision() == null || p.getFechaInicio() == null || p.getFechaFin() == null) {
            throw new IllegalArgumentException("Las tres fechas son obligatorias.");
        }
        if (p.getFechaFin().isBefore(p.getFechaInicio())) throw new IllegalArgumentException("La fecha final no puede ser anterior al inicio.");
        if (p.getPrima() == null || p.getPrima().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("La prima no puede ser negativa.");
        }
        if (p.getPrima().scale() > 2 || p.getPrima().precision() - p.getPrima().scale() > 10) {
            throw new IllegalArgumentException("Prima fuera de rango DECIMAL(12,2).");
        }
        if (!"PENDIENTE".equals(p.getEstatus()) && !"ACTIVA".equals(p.getEstatus()) &&
            !"CANCELADA".equals(p.getEstatus())) {
            throw new IllegalArgumentException("Estatus inválido para MariaDB.");
        }
        // Política de la primera versión: lo futuro se guarda PENDIENTE y se activa después.
        if ("ACTIVA".equals(p.getEstatus()) && (p.getFechaInicio().isAfter(LocalDate.now()) ||
            p.getFechaFin().isBefore(LocalDate.now()))) {
            throw new IllegalArgumentException("Solo puede activarse una póliza vigente hoy; las futuras permanecen PENDIENTE.");
        }
    }

    /** Lógica pura para pruebas unitarias; intervalos con extremos inclusivos. */
    public static boolean seSuperponen(LocalDate inicioA, LocalDate finA, LocalDate inicioB, LocalDate finB) {
        if (inicioA == null || finA == null || inicioB == null || finB == null) {
            throw new IllegalArgumentException("Las fechas no pueden ser nulas.");
        }
        return !inicioA.isAfter(finB) && !finA.isBefore(inicioB);
    }
}

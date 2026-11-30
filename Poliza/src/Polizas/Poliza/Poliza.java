package Polizas.Poliza;

import java.math.BigDecimal;
import java.time.LocalDate;

/** Entidad del dominio. Sin SQL ni componentes Swing. */
public class Poliza {
    private int idPoliza;
    private int idCliente;
    private int idVehiculo;
    private int idDespacho;
    private int idCobertura;
    private int idAgente;
    private int idAdmin;
    private String numeroPoliza;
    private LocalDate fechaEmision;
    private LocalDate fechaInicio;
    private LocalDate fechaFin;
    private BigDecimal prima;
    private String estatus = "PENDIENTE";

    public int getIdPoliza() { return idPoliza; }
    public void setIdPoliza(int v) { idPoliza = v; }
    public int getIdCliente() { return idCliente; }
    public void setIdCliente(int v) { idCliente = v; }
    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int v) { idVehiculo = v; }
    public int getIdDespacho() { return idDespacho; }
    public void setIdDespacho(int v) { idDespacho = v; }
    public int getIdCobertura() { return idCobertura; }
    public void setIdCobertura(int v) { idCobertura = v; }
    public int getIdAgente() { return idAgente; }
    public void setIdAgente(int v) { idAgente = v; }
    public int getIdAdmin() { return idAdmin; }
    public void setIdAdmin(int v) { idAdmin = v; }
    public String getNumeroPoliza() { return numeroPoliza; }
    public void setNumeroPoliza(String v) { numeroPoliza = v; }
    public LocalDate getFechaEmision() { return fechaEmision; }
    public void setFechaEmision(LocalDate v) { fechaEmision = v; }
    public LocalDate getFechaInicio() { return fechaInicio; }
    public void setFechaInicio(LocalDate v) { fechaInicio = v; }
    public LocalDate getFechaFin() { return fechaFin; }
    public void setFechaFin(LocalDate v) { fechaFin = v; }
    public BigDecimal getPrima() { return prima; }
    public void setPrima(BigDecimal v) { prima = v; }
    public String getEstatus() { return estatus; }
    public void setEstatus(String v) { estatus = v; }

    /** Estado informativo; VENCIDA no se almacena como valor del ENUM MariaDB. */
    public String getEstadoVisible() {
        if ("ACTIVA".equals(estatus) && fechaFin != null && fechaFin.isBefore(LocalDate.now())) {
            return "VENCIDA";
        }
        return estatus;
    }
}

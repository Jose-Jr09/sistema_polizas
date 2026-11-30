package Polizas.Vehiculo;

/** Entidad que representa una unidad vehicular, sin asociarla directamente a un cliente. */
public class Vehiculo {
    private int idVehiculo;
    private int idModelo;
    private int idTipo;
    private String placa;
    private String numeroSerie;
    private String motor;
    private String uso;
    private Integer numeroAsientos;
    private boolean activo = true;

    public Vehiculo() { }

    public int getIdVehiculo() { return idVehiculo; }
    public void setIdVehiculo(int idVehiculo) { this.idVehiculo = idVehiculo; }

    public int getIdModelo() { return idModelo; }
    public void setIdModelo(int idModelo) { this.idModelo = idModelo; }

    public int getIdTipo() { return idTipo; }
    public void setIdTipo(int idTipo) { this.idTipo = idTipo; }

    public String getPlaca() { return placa; }
    public void setPlaca(String placa) { this.placa = placa; }

    public String getNumeroSerie() { return numeroSerie; }
    public void setNumeroSerie(String numeroSerie) { this.numeroSerie = numeroSerie; }

    public String getMotor() { return motor; }
    public void setMotor(String motor) { this.motor = motor; }

    public String getUso() { return uso; }
    public void setUso(String uso) { this.uso = uso; }

    public Integer getNumeroAsientos() { return numeroAsientos; }
    public void setNumeroAsientos(Integer numeroAsientos) { this.numeroAsientos = numeroAsientos; }

    public boolean isActivo() { return activo; }
    public void setActivo(boolean activo) { this.activo = activo; }
}

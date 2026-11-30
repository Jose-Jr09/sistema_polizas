
package Polizas.Vehiculo;

public class Vehiculo {

    private int idVehiculo;
    private String numeroSerie;
    private String placas;
    private int anio;
    private String uso;
    private int idCliente;
    private int idModelo;
    private int idTipoVehiculo;

    public Vehiculo() {
    }

    public Vehiculo(int idVehiculo, String numeroSerie, String placas,
            int anio, String uso, int idCliente, int idModelo,
            int idTipoVehiculo) {

        this.idVehiculo = idVehiculo;
        this.numeroSerie = numeroSerie;
        this.placas = placas;
        this.anio = anio;
        this.uso = uso;
        this.idCliente = idCliente;
        this.idModelo = idModelo;
        this.idTipoVehiculo = idTipoVehiculo;
    }

    public int getIdVehiculo() {
        return idVehiculo;
    }

    public void setIdVehiculo(int idVehiculo) {
        this.idVehiculo = idVehiculo;
    }

    public String getNumeroSerie() {
        return numeroSerie;
    }

    public void setNumeroSerie(String numeroSerie) {
        this.numeroSerie = numeroSerie;
    }

    public String getPlacas() {
        return placas;
    }

    public void setPlacas(String placas) {
        this.placas = placas;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    public String getUso() {
        return uso;
    }

    public void setUso(String uso) {
        this.uso = uso;
    }

    public int getIdCliente() {
        return idCliente;
    }

    public void setIdCliente(int idCliente) {
        this.idCliente = idCliente;
    }

    public int getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(int idModelo) {
        this.idModelo = idModelo;
    }

    public int getIdTipoVehiculo() {
        return idTipoVehiculo;
    }

    public void setIdTipoVehiculo(int idTipoVehiculo) {
        this.idTipoVehiculo = idTipoVehiculo;
    }
}

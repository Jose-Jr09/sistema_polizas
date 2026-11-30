package Polizas.Modelo;

/** Entidad de dominio: una combinación de marca, modelo comercial y año. */
public class Modelo {
    private int idModelo;
    private String nombre;
    private int anioModelo;
    private int idMarca;

    public Modelo() {
    }

    public Modelo(int idModelo, String nombre, int anioModelo, int idMarca) {
        this.idModelo = idModelo;
        this.nombre = nombre;
        this.anioModelo = anioModelo;
        this.idMarca = idMarca;
    }

    public int getIdModelo() { return idModelo; }
    public void setIdModelo(int idModelo) { this.idModelo = idModelo; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public int getAnioModelo() { return anioModelo; }
    public void setAnioModelo(int anioModelo) { this.anioModelo = anioModelo; }

    public int getIdMarca() { return idMarca; }
    public void setIdMarca(int idMarca) { this.idMarca = idMarca; }
}


package Polizas.Modelo;

public class Modelo {

    private int idModelo;
    private String nombre;
    private int idMarca;

    public Modelo() {
    }

    public Modelo(int idModelo, String nombre, int idMarca) {
        this.idModelo = idModelo;
        this.nombre = nombre;
        this.idMarca = idMarca;
    }

    public int getIdModelo() {
        return idModelo;
    }

    public void setIdModelo(int idModelo) {
        this.idModelo = idModelo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getIdMarca() {
        return idMarca;
    }

    public void setIdMarca(int idMarca) {
        this.idMarca = idMarca;
    }
}

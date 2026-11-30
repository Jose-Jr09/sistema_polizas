
package Polizas.Despacho;

public class Despacho {

    private int idDespacho;
    private String nombre;

    public Despacho() {
    }

    public Despacho(int idDespacho, String nombre) {
        this.idDespacho = idDespacho;
        this.nombre = nombre;
    }

    public int getIdDespacho() {
        return idDespacho;
    }

    public void setIdDespacho(int idDespacho) {
        this.idDespacho = idDespacho;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}

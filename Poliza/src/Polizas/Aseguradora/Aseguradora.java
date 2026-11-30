
package Polizas.Aseguradora;

public class Aseguradora {

    private int idAseguradora;
    private String nombre;
    private String telefono;

    public Aseguradora() {
    }

    public Aseguradora(int idAseguradora, String nombre, String telefono) {
        this.idAseguradora = idAseguradora;
        this.nombre = nombre;
        this.telefono = telefono;
    }

    public int getIdAseguradora() {
        return idAseguradora;
    }

    public void setIdAseguradora(int idAseguradora) {
        this.idAseguradora = idAseguradora;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
}

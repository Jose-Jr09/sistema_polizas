
package Polizas.Agente;

public class Agente {

    private int idAgente;
    private String nombre;
    private String telefono;
    private String correo;
    private String tipoAgente;
    private int idDespacho;

    public Agente() {
    }

    public Agente(int idAgente, String nombre, String telefono,
                  String correo, String tipoAgente, int idDespacho) {
        this.idAgente = idAgente;
        this.nombre = nombre;
        this.telefono = telefono;
        this.correo = correo;
        this.tipoAgente = tipoAgente;
        this.idDespacho = idDespacho;
    }

    public int getIdAgente() {
        return idAgente;
    }

    public void setIdAgente(int idAgente) {
        this.idAgente = idAgente;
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

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public String getTipoAgente() {
        return tipoAgente;
    }

    public void setTipoAgente(String tipoAgente) {
        this.tipoAgente = tipoAgente;
    }

    public int getIdDespacho() {
        return idDespacho;
    }

    public void setIdDespacho(int idDespacho) {
        this.idDespacho = idDespacho;
    }
}

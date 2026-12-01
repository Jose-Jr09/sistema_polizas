package Polizas.Agente;

/** Representa un agente de venta; ADMINISTRADOR se registra en otra tabla. */
public class Agente {
    private int idAgente;
    private int idDespacho;
    private String nombre;
    private String telefono;
    private String email;
    private String nombreDespacho;

    public Agente() { }
    public int getIdAgente() { return idAgente; }
    public void setIdAgente(int idAgente) { this.idAgente = idAgente; }
    public int getIdDespacho() { return idDespacho; }
    public void setIdDespacho(int idDespacho) { this.idDespacho = idDespacho; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getNombreDespacho() { return nombreDespacho; }
    public void setNombreDespacho(String nombreDespacho) { this.nombreDespacho = nombreDespacho; }
}

package Polizas.Cobertura;

import java.math.BigDecimal;


public class Cobertura {
    private int idCobertura;
    private int idCompania;
    private String nombrePaquete;
    private int version = 1;
    private String descripcion;
    private BigDecimal primaBase = BigDecimal.ZERO;
    private boolean vigente = true;
    private String nombreCompania;

    public Cobertura() { }

    public int getIdCobertura() { return idCobertura; }
    
    public void setIdCobertura(int idCobertura) { this.idCobertura = idCobertura; }
    
    public int getIdCompania() { return idCompania; }
    
    public void setIdCompania(int idCompania) { this.idCompania = idCompania; }
    
    public String getNombrePaquete() { return nombrePaquete; }
    public void setNombrePaquete(String nombrePaquete) { this.nombrePaquete = nombrePaquete; }
    public int getVersion() { return version; }
    
    public void setVersion(int version) { this.version = version; }
    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
    public BigDecimal getPrimaBase() { return primaBase; }
    
    public void setPrimaBase(BigDecimal primaBase) { this.primaBase = primaBase; }
    public boolean isVigente() { return vigente; }
    
    public void setVigente(boolean vigente) { this.vigente = vigente; }
    public String getNombreCompania() { return nombreCompania; }
    public void setNombreCompania(String nombreCompania) { this.nombreCompania = nombreCompania; }
}

package Polizas.General;

/** Par id/nombre para JComboBox: la vista muestra nombres y guarda IDs reales. */
public final class OpcionCatalogo {
    private final int id;
    private final String nombre;

    public OpcionCatalogo(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() { return nombre + " (ID " + id + ")"; }
}


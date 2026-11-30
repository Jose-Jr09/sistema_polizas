package Polizas.Modelo;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.SpinnerNumberModel;
import javax.swing.table.DefaultTableModel;

/** Vista del catálogo de modelos. No contiene SQL. */
public class ModeloVista extends JPanel {
    final JTextField txtNombre = new JTextField(15);
    final JSpinner spnAnio = new JSpinner(new SpinnerNumberModel(2026, 1900, 2155, 1));
    final JComboBox<MarcaOpcion> cmbMarca = new JComboBox<>();

    final DefaultTableModel modeloTabla = new DefaultTableModel(
        new String[]{"ID", "Modelo", "Año", "ID Marca", "Marca"}, 0
    ) {
        @Override public boolean isCellEditable(int fila, int columna) { return false; }
    };
    final JTable tabla = new JTable(modeloTabla);
    final JButton btnGuardar = new JButton("Guardar");
    final JButton btnModificar = new JButton("Modificar");
    final JButton btnEliminar = new JButton("Eliminar");
    final JButton btnLimpiar = new JButton("Limpiar");

    public ModeloVista() {
        setLayout(new BorderLayout(10, 10));
        JLabel titulo = new JLabel("Catálogo de modelos");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 6));
        formulario.add(new JLabel("Modelo:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Año:"));
        formulario.add(spnAnio);
        formulario.add(new JLabel("Marca:"));
        cmbMarca.setPrototypeDisplayValue(new MarcaOpcion(0, "Marca de ejemplo larga"));
        formulario.add(cmbMarca);
        formulario.add(btnGuardar);
        formulario.add(btnModificar);
        formulario.add(btnEliminar);
        formulario.add(btnLimpiar);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        JPanel centro = new JPanel(new BorderLayout(5, 10));
        centro.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(centro, BorderLayout.CENTER);
    }

    public String getNombre() { return txtNombre.getText().trim(); }
    public int getAnioModelo() { return ((Number) spnAnio.getValue()).intValue(); }
    public int getIdMarcaSeleccionada() {
        MarcaOpcion item = (MarcaOpcion) cmbMarca.getSelectedItem();
        return item == null ? -1 : item.id;
    }

    public void cargarMarcas(Map<Integer, String> marcas) {
        int seleccionado = getIdMarcaSeleccionada();
        cmbMarca.removeAllItems();
        for (Map.Entry<Integer, String> e : marcas.entrySet()) {
            cmbMarca.addItem(new MarcaOpcion(e.getKey(), e.getValue()));
        }
        seleccionarMarca(seleccionado);
    }

    public void seleccionarMarca(int idMarca) {
        for (int i = 0; i < cmbMarca.getItemCount(); i++) {
            if (cmbMarca.getItemAt(i).id == idMarca) {
                cmbMarca.setSelectedIndex(i);
                return;
            }
        }
        if (cmbMarca.getItemCount() > 0) cmbMarca.setSelectedIndex(0);
    }

    public void seleccionarDatos(Modelo m) {
        txtNombre.setText(m.getNombre());
        spnAnio.setValue(m.getAnioModelo());
        seleccionarMarca(m.getIdMarca());
    }

    public void limpiar() {
        txtNombre.setText("");
        spnAnio.setValue(2026);
        if (cmbMarca.getItemCount() > 0) cmbMarca.setSelectedIndex(0);
        tabla.clearSelection();
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(this,
            "¿Deseas eliminar este modelo? Si está asociado a vehículos, MariaDB lo impedirá.",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION
        ) == JOptionPane.YES_OPTION;
    }

    public static final class MarcaOpcion {
        final int id;
        final String nombre;
        MarcaOpcion(int id, String nombre) { this.id = id; this.nombre = nombre; }
        @Override public String toString() { return nombre; }
    }
}

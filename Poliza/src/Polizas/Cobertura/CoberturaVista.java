package Polizas.Cobertura;

import Polizas.General.OpcionCatalogo;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

/** Formulario Swing de paquetes por compañía y versión. */
public class CoberturaVista extends JPanel {
    JTextField txtNombre = new JTextField(13);
    JTextArea txtDescripcion = new JTextArea(2, 17);
    JTextField txtPrimaBase = new JTextField("0.00", 8);
    JSpinner spVersion = new JSpinner(new SpinnerNumberModel(1, 1, 999, 1));
    JCheckBox chkVigente = new JCheckBox("Vigente", true);
    JComboBox<OpcionCatalogo> cmbCompania = new JComboBox<>();
    JTable tabla;
    DefaultTableModel modeloTabla;
    JButton btnGuardar = new JButton("Guardar");
    JButton btnModificar = new JButton("Modificar");
    JButton btnEliminar = new JButton("Eliminar");
    JButton btnLimpiar = new JButton("Limpiar");
    JButton btnActualizar = new JButton("Recargar catálogos");

    public CoberturaVista() {
        super(new BorderLayout(8, 8));
        JLabel titulo = new JLabel("Catálogo de paquetes de cobertura");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 16, 5, 16));
        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        formulario.add(new JLabel("Aseguradora:"));
        cmbCompania.setPreferredSize(new Dimension(200, 26));
        formulario.add(cmbCompania);
        formulario.add(new JLabel("Paquete:"));
        formulario.add(txtNombre);
        formulario.add(new JLabel("Versión:"));
        formulario.add(spVersion);
        formulario.add(new JLabel("Prima base:"));
        formulario.add(txtPrimaBase);
        formulario.add(chkVigente);
        formulario.add(new JLabel("Descripción:"));
        txtDescripcion.setLineWrap(true);
        txtDescripcion.setWrapStyleWord(true);
        formulario.add(new JScrollPane(txtDescripcion));
        formulario.add(btnGuardar);
        formulario.add(btnModificar);
        formulario.add(btnEliminar);
        formulario.add(btnLimpiar);
        formulario.add(btnActualizar);

        modeloTabla = new DefaultTableModel(new String[]{
            "ID", "Paquete", "Versión", "ID Compañía", "Aseguradora", "Prima base", "Vigente", "Descripción"
        }, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        JPanel central = new JPanel(new BorderLayout(5, 8));
        central.setBorder(BorderFactory.createEmptyBorder(8, 16, 15, 16));
        central.add(formulario, BorderLayout.NORTH);
        central.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(central, BorderLayout.CENTER);
    }

    public String getNombre() { return txtNombre.getText().trim(); }
    public String getDescripcion() { return txtDescripcion.getText().trim(); }
    public String getPrimaBase() { return txtPrimaBase.getText().trim(); }
    public int getVersion() { return (Integer) spVersion.getValue(); }
    public int getIdCompania() {
        OpcionCatalogo o = (OpcionCatalogo) cmbCompania.getSelectedItem();
        return o == null ? 0 : o.getId();
    }
    public boolean isVigente() { return chkVigente.isSelected(); }

    public void seleccionarCompania(int id) {
        for (int i = 0; i < cmbCompania.getItemCount(); i++) {
            if (cmbCompania.getItemAt(i).getId() == id) { cmbCompania.setSelectedIndex(i); return; }
        }
        cmbCompania.setSelectedIndex(-1);
    }
    public void limpiar() {
        txtNombre.setText("");
        txtDescripcion.setText("");
        txtPrimaBase.setText("0.00");
        spVersion.setValue(1);
        chkVigente.setSelected(true);
        tabla.clearSelection();
    }
    public void mostrarMensaje(String m) { JOptionPane.showMessageDialog(this, m); }
    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(this, "¿Eliminar físicamente este paquete?", "Confirmar",
            JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }
}

package Polizas.Agente;

import Polizas.General.OpcionCatalogo;
import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class AgenteVista extends JPanel {
    JTextField txtNombre = new JTextField(14);
    JTextField txtTelefono = new JTextField(12);
    JTextField txtCorreo = new JTextField(18);
    JComboBox<OpcionCatalogo> cmbDespacho = new JComboBox<>();
    JTable tabla;
    DefaultTableModel modeloTabla;
    JButton btnGuardar = new JButton("Guardar");
    JButton btnModificar = new JButton("Modificar");
    JButton btnEliminar = new JButton("Eliminar");
    JButton btnLimpiar = new JButton("Limpiar");
    JButton btnActualizar = new JButton("Recargar catálogos");

    public AgenteVista() {
        super(new BorderLayout(8, 8));
        JLabel titulo = new JLabel("Catálogo de agentes de venta");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 16, 5, 16));
        add(titulo, BorderLayout.NORTH);
        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        formulario.add(new JLabel("Nombre:")); formulario.add(txtNombre);
        formulario.add(new JLabel("Teléfono:")); formulario.add(txtTelefono);
        formulario.add(new JLabel("Correo:")); formulario.add(txtCorreo);
        formulario.add(new JLabel("Despacho:"));
        cmbDespacho.setPreferredSize(new Dimension(190, 26));
        formulario.add(cmbDespacho);
        formulario.add(btnGuardar);
        formulario.add(btnModificar);
        formulario.add(btnEliminar);
        formulario.add(btnLimpiar);
        formulario.add(btnActualizar);

        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre", "Teléfono", "Correo", "ID despacho", "Despacho"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setAutoCreateRowSorter(true);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JPanel central = new JPanel(new BorderLayout(6, 6));
        central.setBorder(BorderFactory.createEmptyBorder(8, 16, 15, 16));
        central.add(formulario, BorderLayout.NORTH);
        central.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(central, BorderLayout.CENTER);
    }

    public String getNombre() { return txtNombre.getText().trim(); }
    public String getTelefono() { return txtTelefono.getText().trim(); }
    public String getCorreo() { return txtCorreo.getText().trim(); }
    public int getIdDespacho() {
        OpcionCatalogo item = (OpcionCatalogo) cmbDespacho.getSelectedItem();
        return item == null ? 0 : item.getId();
    }
    public void seleccionarDespacho(int id) {
        for (int i = 0; i < cmbDespacho.getItemCount(); i++) {
            if (cmbDespacho.getItemAt(i).getId() == id) { cmbDespacho.setSelectedIndex(i); return; }
        }
        cmbDespacho.setSelectedIndex(-1);
    }
    public void limpiar() {
        txtNombre.setText(""); txtTelefono.setText(""); txtCorreo.setText(""); tabla.clearSelection();
    }
    public void mostrarMensaje(String mensaje) { JOptionPane.showMessageDialog(this, mensaje); }
    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(this, "¿Eliminar físicamente este agente de venta?",
            "Confirmar", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }
}

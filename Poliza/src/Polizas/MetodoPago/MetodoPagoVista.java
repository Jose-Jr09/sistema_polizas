package Polizas.MetodoPago;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class MetodoPagoVista extends JPanel {
    JTextField txtNombre = new JTextField(20);
    JTable tabla;
    DefaultTableModel modeloTabla;
    JButton btnGuardar = new JButton("Guardar");
    JButton btnModificar = new JButton("Modificar");
    JButton btnEliminar = new JButton("Eliminar");
    JButton btnLimpiar = new JButton("Limpiar");
    JButton btnActualizar = new JButton("Recargar");

    public MetodoPagoVista() {
        super(new BorderLayout(6, 6));
        JLabel titulo = new JLabel("Catálogo de métodos de pago");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 16, 5, 16));
        add(titulo, BorderLayout.NORTH);
        JPanel form = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        form.add(new JLabel("Nombre del método:")); form.add(txtNombre);
        form.add(btnGuardar); form.add(btnModificar); form.add(btnEliminar);
        form.add(btnLimpiar); form.add(btnActualizar);
        modeloTabla = new DefaultTableModel(new String[]{"ID", "Nombre"}, 0) {
            @Override public boolean isCellEditable(int row, int col) { return false; }
        };
        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        JPanel central = new JPanel(new BorderLayout(6, 6));
        central.setBorder(BorderFactory.createEmptyBorder(8, 16, 16, 16));
        central.add(form, BorderLayout.NORTH);
        central.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(central, BorderLayout.CENTER);
    }
    public String getNombre() { return txtNombre.getText().trim(); }
    public void limpiar() { txtNombre.setText(""); tabla.clearSelection(); }
    public void mostrarMensaje(String m) { JOptionPane.showMessageDialog(this, m); }
    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(this, "¿Eliminar este método de pago?", "Confirmar",
            JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }
}

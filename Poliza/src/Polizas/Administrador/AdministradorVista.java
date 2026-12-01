package Polizas.Administrador;

import Polizas.General.OpcionCatalogo;
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Vista Swing: muestra datos y solicita acciones, sin SQL. */
public class AdministradorVista extends JPanel {
    final JTextField txtNombre = new JTextField(16);
    final JTextField txtTelefono = new JTextField(12);
    final JTextField txtEmail = new JTextField(19);
    final JComboBox<OpcionCatalogo> cmbDespacho = new JComboBox<>();
    final JButton btnGuardar = new JButton("Guardar");
    final JButton btnModificar = new JButton("Modificar");
    final JButton btnEliminar = new JButton("Eliminar");
    final JButton btnLimpiar = new JButton("Limpiar");
    final JButton btnRecargar = new JButton("Recargar catálogos");
    final DefaultTableModel modeloTabla = new DefaultTableModel(
        new String[]{"ID", "Nombre", "Teléfono", "Correo", "ID despacho", "Despacho"}, 0) {
        @Override public boolean isCellEditable(int row, int column) { return false; }
    };
    final JTable tabla = new JTable(modeloTabla);

    public AdministradorVista() {
        super(new BorderLayout(8, 8));
        JLabel titulo = new JLabel("Catálogo de administradores");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(12, 16, 8, 16));
        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 8));
        formulario.add(new JLabel("Nombre *:")); formulario.add(txtNombre);
        formulario.add(new JLabel("Teléfono:")); formulario.add(txtTelefono);
        formulario.add(new JLabel("Correo:")); formulario.add(txtEmail);
        formulario.add(new JLabel("Despacho *:"));
        cmbDespacho.setPreferredSize(new Dimension(205, 28));
        formulario.add(cmbDespacho);
        formulario.add(btnGuardar);
        formulario.add(btnModificar);
        formulario.add(btnEliminar);
        formulario.add(btnLimpiar);
        formulario.add(btnRecargar);

        JPanel contenido = new JPanel(new BorderLayout(6, 6));
        contenido.setBorder(BorderFactory.createEmptyBorder(8, 16, 15, 16));
        contenido.add(formulario, BorderLayout.NORTH);
        tabla.setAutoCreateRowSorter(true);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        contenido.add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(contenido, BorderLayout.CENTER);
    }

    public String getNombre() { return txtNombre.getText().trim(); }
    public String getTelefono() { return txtTelefono.getText().trim(); }
    public String getEmail() { return txtEmail.getText().trim(); }
    public int getIdDespacho() {
        OpcionCatalogo x = (OpcionCatalogo) cmbDespacho.getSelectedItem();
        return x == null ? 0 : x.getId();
    }
    public void seleccionarDespacho(int id) {
        for (int i = 0; i < cmbDespacho.getItemCount(); i++) {
            if (cmbDespacho.getItemAt(i).getId() == id) {
                cmbDespacho.setSelectedIndex(i);
                return;
            }
        }
        cmbDespacho.setSelectedIndex(-1);
    }
    public void limpiar() {
        txtNombre.setText("");
        txtTelefono.setText("");
        txtEmail.setText("");
        tabla.clearSelection();
    }
    public void mensaje(String mensaje) { JOptionPane.showMessageDialog(this, mensaje); }
    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(this,
            "¿Eliminar definitivamente este administrador? No podrá recuperarse.",
            "Confirmar eliminación", JOptionPane.YES_NO_OPTION,
            JOptionPane.WARNING_MESSAGE) == JOptionPane.YES_OPTION;
    }
}

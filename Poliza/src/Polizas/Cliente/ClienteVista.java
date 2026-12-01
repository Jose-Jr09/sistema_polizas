package Polizas.Cliente;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

public class ClienteVista extends JPanel {
    private final JTextField txtNombre = new JTextField();
    private final JTextField txtApellidoPaterno = new JTextField();
    private final JTextField txtApellidoMaterno = new JTextField();
    private final JTextField txtNumeroIne = new JTextField();
    private final JTextField txtTelefono = new JTextField();
    private final JTextField txtEmail = new JTextField();

    private final JButton btnGuardar = new JButton("Guardar");
    private final JButton btnModificar = new JButton("Modificar");
    private final JButton btnEliminar = new JButton("Eliminar");
    private final JButton btnLimpiar = new JButton("Limpiar");

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
        new Object[]{"ID", "Nombre", "Apellido paterno", "Apellido materno", "INE", "Teléfono", "Email"}, 0) {
            @Override public boolean isCellEditable(int fila, int columna) { return false; }
        };
    private final JTable tablaClientes = new JTable(modeloTabla);

    public ClienteVista() {
        super(new BorderLayout(10, 10));
        JLabel titulo = new JLabel("GESTIÓN DE CLIENTES", JLabel.CENTER);
        titulo.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));
        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridLayout(6, 2, 10, 10));
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del cliente"));
        formulario.add(new JLabel("Nombre *:")); formulario.add(txtNombre);
        formulario.add(new JLabel("Apellido paterno *:")); formulario.add(txtApellidoPaterno);
        formulario.add(new JLabel("Apellido materno:")); formulario.add(txtApellidoMaterno);
        formulario.add(new JLabel("Número de INE *:")); formulario.add(txtNumeroIne);
        formulario.add(new JLabel("Teléfono *:")); formulario.add(txtTelefono);
        formulario.add(new JLabel("Correo electrónico:")); formulario.add(txtEmail);

        JPanel botones = new JPanel(new GridLayout(1, 4, 10, 10));
        botones.add(btnGuardar); botones.add(btnModificar);
        botones.add(btnEliminar); botones.add(btnLimpiar);
        JPanel superior = new JPanel(new BorderLayout(10, 10));
        superior.add(formulario, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);
        add(superior, BorderLayout.CENTER);

        tablaClientes.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        JScrollPane scroll = new JScrollPane(tablaClientes);
        scroll.setBorder(BorderFactory.createTitledBorder("Clientes registrados"));
        add(scroll, BorderLayout.SOUTH);
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    public Cliente leerFormulario() {
        Cliente c = new Cliente();
        c.setNombre(txtNombre.getText());
        c.setApellidoPaterno(txtApellidoPaterno.getText());
        c.setApellidoMaterno(txtApellidoMaterno.getText());
        c.setNumeroIne(txtNumeroIne.getText());
        c.setTelefono(txtTelefono.getText());
        c.setEmail(txtEmail.getText());
        return c;
    }

    public void limpiarCampos() {
        txtNombre.setText(""); txtApellidoPaterno.setText("");
        txtApellidoMaterno.setText(""); txtNumeroIne.setText("");
        txtTelefono.setText(""); txtEmail.setText("");
        tablaClientes.clearSelection();
    }

    public void llenarCampos(Cliente c) {
        txtNombre.setText(c.getNombre());
        txtApellidoPaterno.setText(c.getApellidoPaterno());
        txtApellidoMaterno.setText(c.getApellidoMaterno());
        txtNumeroIne.setText(c.getNumeroIne());
        txtTelefono.setText(c.getTelefono());
        txtEmail.setText(c.getEmail());
    }

    public DefaultTableModel getModeloTabla() { return modeloTabla; }
    public JTable getTablaClientes() { return tablaClientes; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnModificar() { return btnModificar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public void mostrarMensaje(String msg) { JOptionPane.showMessageDialog(this, msg); }
    public void mostrarError(String msg) { JOptionPane.showMessageDialog(this, msg, "Error", JOptionPane.ERROR_MESSAGE); }
}
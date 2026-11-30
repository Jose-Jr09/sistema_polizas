
package Polizas.Cliente;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class ClienteVista extends JPanel {

    private JTextField txtNombre;
    private JTextField txtApellidos;
    private JTextField txtTelefono;
    private JTextField txtCorreo;
    private JTextField txtDomicilio;

    private JButton btnGuardar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    private JTable tablaClientes;
    private DefaultTableModel modeloTabla;

    public ClienteVista() {

        setLayout(new BorderLayout(10, 10));

        // TÍTULO
        JLabel titulo = new JLabel("GESTIÓN DE CLIENTES");
        titulo.setHorizontalAlignment(JLabel.CENTER);
        titulo.setFont(new java.awt.Font("Arial", java.awt.Font.BOLD, 22));

        add(titulo, BorderLayout.NORTH);

        // FORMULARIO
        JPanel formulario = new JPanel(new GridLayout(5, 2, 10, 10));
        formulario.setBorder(
                BorderFactory.createTitledBorder("Datos del cliente")
        );

        txtNombre = new JTextField();
        txtApellidos = new JTextField();
        txtTelefono = new JTextField();
        txtCorreo = new JTextField();
        txtDomicilio = new JTextField();

        formulario.add(new JLabel("Nombre:"));
        formulario.add(txtNombre);

        formulario.add(new JLabel("Apellidos:"));
        formulario.add(txtApellidos);

        formulario.add(new JLabel("Teléfono:"));
        formulario.add(txtTelefono);

        formulario.add(new JLabel("Correo:"));
        formulario.add(txtCorreo);

        formulario.add(new JLabel("ID domicilio (opcional):"));
        formulario.add(txtDomicilio);

        // BOTONES
        btnGuardar = new JButton("Guardar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        JPanel botones = new JPanel(new GridLayout(1, 4, 10, 10));

        botones.add(btnGuardar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));
        panelSuperior.add(formulario, BorderLayout.CENTER);
        panelSuperior.add(botones, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.CENTER);

        // TABLA
        modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID", "Nombre", "Apellidos",
                    "Teléfono", "Correo", "ID Domicilio"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaClientes = new JTable(modeloTabla);
        tablaClientes.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTabla = new JScrollPane(tablaClientes);
        scrollTabla.setBorder(
                BorderFactory.createTitledBorder("Clientes registrados")
        );

        add(scrollTabla, BorderLayout.SOUTH);

        // ESPACIADO GENERAL
        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    // CAMPOS DEL FORMULARIO

    public String getNombre() {
        return txtNombre.getText().trim();
    }

    public String getApellidos() {
        return txtApellidos.getText().trim();
    }

    public String getTelefono() {
        return txtTelefono.getText().trim();
    }

    public String getCorreo() {
        return txtCorreo.getText().trim();
    }

    public String getDomicilio() {
        return txtDomicilio.getText().trim();
    }

    public void limpiarCampos() {
        txtNombre.setText("");
        txtApellidos.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtDomicilio.setText("");
        tablaClientes.clearSelection();
    }

    public void llenarCampos(Cliente cliente) {
        txtNombre.setText(cliente.getNombre());
        txtApellidos.setText(cliente.getApellidos());
        txtTelefono.setText(cliente.getTelefono());
        txtCorreo.setText(cliente.getCorreo());

        if (cliente.getIdDomicilio() == null) {
            txtDomicilio.setText("");
        } else {
            txtDomicilio.setText(
                    String.valueOf(cliente.getIdDomicilio())
            );
        }
    }

    // TABLA

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }

    public JTable getTablaClientes() {
        return tablaClientes;
    }

    // BOTONES

    public JButton getBtnGuardar() {
        return btnGuardar;
    }

    public JButton getBtnModificar() {
        return btnModificar;
    }

    public JButton getBtnEliminar() {
        return btnEliminar;
    }

    public JButton getBtnLimpiar() {
        return btnLimpiar;
    }

    // MENSAJES

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

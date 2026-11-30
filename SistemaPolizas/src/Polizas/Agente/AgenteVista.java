
package Polizas.Agente;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AgenteVista extends JPanel {

    JTextField txtNombre;
    JTextField txtTelefono;
    JTextField txtCorreo;
    JTextField txtIdDespacho;

    JComboBox<String> cmbTipo;

    JTable tabla;
    DefaultTableModel modeloTabla;

    JButton btnGuardar;
    JButton btnModificar;
    JButton btnEliminar;
    JButton btnLimpiar;

    public AgenteVista() {
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Catálogo de agentes");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));

        formulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(12);
        formulario.add(txtNombre);

        formulario.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField(10);
        formulario.add(txtTelefono);

        formulario.add(new JLabel("Correo:"));
        txtCorreo = new JTextField(14);
        formulario.add(txtCorreo);

        formulario.add(new JLabel("Tipo:"));
        cmbTipo = new JComboBox<>(new String[]{
            "ADMINISTRADOR", "VENTAS"
        });
        formulario.add(cmbTipo);

        formulario.add(new JLabel("ID Despacho:"));
        txtIdDespacho = new JTextField(5);
        formulario.add(txtIdDespacho);

        btnGuardar = new JButton("Guardar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        formulario.add(btnGuardar);
        formulario.add(btnModificar);
        formulario.add(btnEliminar);
        formulario.add(btnLimpiar);

        modeloTabla = new DefaultTableModel(
            new String[]{
                "ID", "Nombre", "Teléfono", "Correo", "Tipo", "ID Despacho"
            }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tabla = new JTable(modeloTabla);
        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        JPanel centro = new JPanel(new BorderLayout(5, 10));
        centro.setBorder(BorderFactory.createEmptyBorder(10, 15, 15, 15));
        centro.add(formulario, BorderLayout.NORTH);
        centro.add(new JScrollPane(tabla), BorderLayout.CENTER);

        add(centro, BorderLayout.CENTER);
    }

    public String getNombre() {
        return txtNombre.getText().trim();
    }

    public String getTelefono() {
        return txtTelefono.getText().trim();
    }

    public String getCorreo() {
        return txtCorreo.getText().trim();
    }

    public String getTipo() {
        return cmbTipo.getSelectedItem().toString();
    }

    public String getIdDespacho() {
        return txtIdDespacho.getText().trim();
    }

    public void limpiar() {
        txtNombre.setText("");
        txtTelefono.setText("");
        txtCorreo.setText("");
        txtIdDespacho.setText("");
        cmbTipo.setSelectedIndex(0);
        tabla.clearSelection();
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(
            this,
            "¿Deseas eliminar este agente?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        ) == JOptionPane.YES_OPTION;
    }
}


package Polizas.Aseguradora;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AseguradoraVista extends JPanel {

    JTextField txtNombre;
    JTextField txtTelefono;

    JTable tabla;
    DefaultTableModel modeloTabla;

    JButton btnGuardar;
    JButton btnModificar;
    JButton btnEliminar;
    JButton btnLimpiar;

    public AseguradoraVista() {
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Catálogo de aseguradoras");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));

        formulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(15);
        formulario.add(txtNombre);

        formulario.add(new JLabel("Teléfono:"));
        txtTelefono = new JTextField(12);
        formulario.add(txtTelefono);

        btnGuardar = new JButton("Guardar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        formulario.add(btnGuardar);
        formulario.add(btnModificar);
        formulario.add(btnEliminar);
        formulario.add(btnLimpiar);

        modeloTabla = new DefaultTableModel(
            new String[]{"ID", "Nombre", "Teléfono"}, 0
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

    public void limpiar() {
        txtNombre.setText("");
        txtTelefono.setText("");
        tabla.clearSelection();
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(
            this,
            "¿Deseas eliminar esta aseguradora?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        ) == JOptionPane.YES_OPTION;
    }
}

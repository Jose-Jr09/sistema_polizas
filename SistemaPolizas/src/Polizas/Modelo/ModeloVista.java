
package Polizas.Modelo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ModeloVista extends JPanel {

    JTextField txtNombre;
    JTextField txtIdMarca;

    JTable tabla;
    DefaultTableModel modeloTabla;

    JButton btnGuardar;
    JButton btnModificar;
    JButton btnEliminar;
    JButton btnLimpiar;

    public ModeloVista() {
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Catálogo de modelos");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));

        formulario.add(new JLabel("Nombre:"));
        txtNombre = new JTextField(15);
        formulario.add(txtNombre);

        formulario.add(new JLabel("ID Marca:"));
        txtIdMarca = new JTextField(6);
        formulario.add(txtIdMarca);

        btnGuardar = new JButton("Guardar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        formulario.add(btnGuardar);
        formulario.add(btnModificar);
        formulario.add(btnEliminar);
        formulario.add(btnLimpiar);

        modeloTabla = new DefaultTableModel(
            new String[]{"ID", "Nombre", "ID Marca"}, 0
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

    public String getIdMarca() {
        return txtIdMarca.getText().trim();
    }

    public void limpiar() {
        txtNombre.setText("");
        txtIdMarca.setText("");
        tabla.clearSelection();
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(
            this,
            "¿Deseas eliminar este modelo?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        ) == JOptionPane.YES_OPTION;
    }
}

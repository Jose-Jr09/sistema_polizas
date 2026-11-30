
package Polizas.TipoVehiculo;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class TipoVehiculoVista extends JPanel {

    JTextField txtNombre;
    JTable tabla;
    DefaultTableModel modeloTabla;

    JButton btnGuardar;
    JButton btnModificar;
    JButton btnEliminar;
    JButton btnLimpiar;

    public TipoVehiculoVista() {
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("Catálogo de tipos de vehículo");
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new FlowLayout(FlowLayout.LEFT));

        formulario.add(new JLabel("Nombre:"));

        txtNombre = new JTextField(20);
        formulario.add(txtNombre);

        btnGuardar = new JButton("Guardar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        formulario.add(btnGuardar);
        formulario.add(btnModificar);
        formulario.add(btnEliminar);
        formulario.add(btnLimpiar);

        modeloTabla = new DefaultTableModel(
            new String[]{"ID", "Nombre"}, 0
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

    public void limpiar() {
        txtNombre.setText("");
        tabla.clearSelection();
    }

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public boolean confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(
            this,
            "¿Deseas eliminar este tipo de vehículo?",
            "Confirmar eliminación",
            JOptionPane.YES_NO_OPTION
        ) == JOptionPane.YES_OPTION;
    }
}


package Polizas.MetodoPago;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MetodoPagoVista extends JPanel {

    JTextField txtNombre;

    JTable tabla;
    DefaultTableModel modeloTabla;

    JButton btnGuardar;
    JButton btnModificar;
    JButton btnEliminar;
    JButton btnLimpiar;

    public MetodoPagoVista() {

        setLayout(new BorderLayout(10, 10));

        JPanel formulario = new JPanel(new GridLayout(2, 2, 5, 5));

        formulario.add(new JLabel("Nombre del método de pago:"));
        txtNombre = new JTextField();
        formulario.add(txtNombre);

        btnGuardar = new JButton("Guardar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        JPanel botones = new JPanel();

        botones.add(btnGuardar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        modeloTabla = new DefaultTableModel(
                new String[]{"ID", "Nombre"}, 0
        );

        tabla = new JTable(modeloTabla);

        add(formulario, BorderLayout.NORTH);
        add(new JScrollPane(tabla), BorderLayout.CENTER);
        add(botones, BorderLayout.SOUTH);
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

    public int confirmarEliminacion() {
        return JOptionPane.showConfirmDialog(
                this,
                "¿Deseas eliminar este método de pago?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );
    }
}

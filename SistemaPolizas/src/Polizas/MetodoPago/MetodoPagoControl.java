
package Polizas.MetodoPago;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MetodoPagoControl {

    private MetodoPagoVista vista;
    private MetodoPagoModelo modelo;

    public MetodoPagoControl(MetodoPagoVista vista) {

        this.vista = vista;
        this.modelo = new MetodoPagoModelo();

        cargarMetodos();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarMetodo();
            }
        });
    }

    private void cargarMetodos() {

        try {
            List<MetodoPago> lista = modelo.listar();

            DefaultTableModel tabla =
                    (DefaultTableModel) vista.tabla.getModel();

            tabla.setRowCount(0);

            for (MetodoPago metodo : lista) {
                tabla.addRow(new Object[]{
                    metodo.getIdMetodoPago(),
                    metodo.getNombre()
                });
            }

        } catch (SQLException e) {
            vista.mostrarMensaje(
                    "Error al cargar métodos de pago: " + e.getMessage()
            );
        }
    }

    private void guardar() {

        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre del método de pago.");
            return;
        }

        try {
            MetodoPago metodo = new MetodoPago();
            metodo.setNombre(nombre);

            modelo.insertar(metodo);

            vista.mostrarMensaje("Método de pago registrado correctamente.");
            vista.limpiar();
            cargarMetodos();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                    "No se pudo registrar el método de pago: " + e.getMessage()
            );
        }
    }

    private void modificar() {

        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un método de pago.");
            return;
        }

        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre del método de pago.");
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            MetodoPago metodo = new MetodoPago(id, nombre);

            modelo.actualizar(metodo);

            vista.mostrarMensaje("Método de pago actualizado correctamente.");
            vista.limpiar();
            cargarMetodos();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                    "No se pudo modificar el método de pago: " + e.getMessage()
            );
        }
    }

    private void eliminar() {

        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un método de pago.");
            return;
        }

        if (vista.confirmarEliminacion() != JOptionPane.YES_OPTION) {
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            modelo.eliminar(id);

            vista.mostrarMensaje("Método de pago eliminado correctamente.");
            vista.limpiar();
            cargarMetodos();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                    "No se pudo eliminar. Es posible que este método "
                    + "ya esté asociado a un pago.\n" + e.getMessage()
            );
        }
    }

    private void seleccionarMetodo() {

        int fila = vista.tabla.getSelectedRow();

        if (fila != -1) {
            String nombre = vista.tabla.getValueAt(fila, 1).toString();
            vista.txtNombre.setText(nombre);
        }
    }
}


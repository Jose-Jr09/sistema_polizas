
package Polizas.Despacho;

import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class DespachoControl {

    private DespachoVista vista;
    private DespachoModelo modelo;

    public DespachoControl(DespachoVista vista) {
        this.vista = vista;
        this.modelo = new DespachoModelo();

        cargarDespachos();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarDespacho();
            }
        });
    }

    private void cargarDespachos() {
        try {
            List<Despacho> lista = modelo.listar();

            DefaultTableModel tabla =
                (DefaultTableModel) vista.tabla.getModel();

            tabla.setRowCount(0);

            for (Despacho d : lista) {
                tabla.addRow(new Object[]{
                    d.getIdDespacho(),
                    d.getNombre()
                });
            }

        } catch (SQLException e) {
            vista.mostrarMensaje("Error al cargar despachos: " + e.getMessage());
        }
    }

    private void guardar() {
        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre del despacho.");
            return;
        }

        try {
            Despacho d = new Despacho();
            d.setNombre(nombre);

            modelo.insertar(d);

            vista.mostrarMensaje("Despacho registrado correctamente.");
            vista.limpiar();
            cargarDespachos();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo guardar: " + e.getMessage());
        }
    }

    private void modificar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un despacho.");
            return;
        }

        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre del despacho.");
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            Despacho d = new Despacho(id, nombre);
            modelo.actualizar(d);

            vista.mostrarMensaje("Despacho modificado correctamente.");
            vista.limpiar();
            cargarDespachos();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo modificar: " + e.getMessage());
        }
    }

    private void eliminar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un despacho.");
            return;
        }

        if (!vista.confirmarEliminacion()) {
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            modelo.eliminar(id);

            vista.mostrarMensaje("Despacho eliminado correctamente.");
            vista.limpiar();
            cargarDespachos();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo eliminar. Comprueba que ningún agente pertenezca a este despacho.\n"
                + e.getMessage()
            );
        }
    }

    private void seleccionarDespacho() {
        int fila = vista.tabla.getSelectedRow();

        if (fila != -1) {
            vista.txtNombre.setText(
                vista.tabla.getValueAt(fila, 1).toString()
            );
        }
    }
}

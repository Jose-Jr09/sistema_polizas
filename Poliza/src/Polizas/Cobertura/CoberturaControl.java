
package Polizas.Cobertura;

import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class CoberturaControl {

    private CoberturaVista vista;
    private CoberturaModelo modelo;

    public CoberturaControl(CoberturaVista vista) {
        this.vista = vista;
        this.modelo = new CoberturaModelo();

        cargarCoberturas();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarCobertura();
            }
        });
    }

    private void cargarCoberturas() {
        try {
            List<Cobertura> lista = modelo.listar();

            DefaultTableModel tabla =
                (DefaultTableModel) vista.tabla.getModel();

            tabla.setRowCount(0);

            for (Cobertura c : lista) {
                tabla.addRow(new Object[]{
                    c.getIdCobertura(),
                    c.getNombre(),
                    c.getDescripcion()
                });
            }

        } catch (SQLException e) {
            vista.mostrarMensaje("Error al cargar coberturas: " + e.getMessage());
        }
    }

    private void guardar() {
        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre de la cobertura.");
            return;
        }

        try {
            Cobertura c = new Cobertura();
            c.setNombre(nombre);
            c.setDescripcion(
                vista.getDescripcion().isEmpty() ? null : vista.getDescripcion()
            );

            modelo.insertar(c);

            vista.mostrarMensaje("Cobertura registrada correctamente.");
            vista.limpiar();
            cargarCoberturas();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo guardar: " + e.getMessage());
        }
    }

    private void modificar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona una cobertura.");
            return;
        }

        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre de la cobertura.");
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            Cobertura c = new Cobertura(
                id,
                nombre,
                vista.getDescripcion().isEmpty() ? null : vista.getDescripcion()
            );

            modelo.actualizar(c);

            vista.mostrarMensaje("Cobertura modificada correctamente.");
            vista.limpiar();
            cargarCoberturas();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo modificar: " + e.getMessage());
        }
    }

    private void eliminar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona una cobertura.");
            return;
        }

        if (!vista.confirmarEliminacion()) {
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            modelo.eliminar(id);

            vista.mostrarMensaje("Cobertura eliminada correctamente.");
            vista.limpiar();
            cargarCoberturas();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo eliminar. Comprueba que ninguna póliza utilice esta cobertura.\n"
                + e.getMessage()
            );
        }
    }

    private void seleccionarCobertura() {
        int fila = vista.tabla.getSelectedRow();

        if (fila != -1) {
            vista.txtNombre.setText(
                vista.tabla.getValueAt(fila, 1).toString()
            );

            Object descripcion = vista.tabla.getValueAt(fila, 2);

            vista.txtDescripcion.setText(
                descripcion == null ? "" : descripcion.toString()
            );
        }
    }
}


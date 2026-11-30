
package Polizas.TipoVehiculo;

import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class TipoVehiculoControl {

    private TipoVehiculoVista vista;
    private TipoVehiculoModelo modelo;

    public TipoVehiculoControl(TipoVehiculoVista vista) {
        this.vista = vista;
        this.modelo = new TipoVehiculoModelo();

        cargarTipos();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarTipo();
            }
        });
    }

    private void cargarTipos() {
        try {
            List<TipoVehiculo> tipos = modelo.listar();

            DefaultTableModel tabla =
                (DefaultTableModel) vista.tabla.getModel();

            tabla.setRowCount(0);

            for (TipoVehiculo tipo : tipos) {
                tabla.addRow(new Object[]{
                    tipo.getIdTipoVehiculo(),
                    tipo.getNombre()
                });
            }

        } catch (SQLException e) {
            vista.mostrarMensaje("Error al cargar tipos: " + e.getMessage());
        }
    }

    private void guardar() {
        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre del tipo de vehículo.");
            return;
        }

        try {
            TipoVehiculo tipo = new TipoVehiculo();
            tipo.setNombre(nombre);

            modelo.insertar(tipo);

            vista.mostrarMensaje("Tipo de vehículo registrado correctamente.");
            vista.limpiar();
            cargarTipos();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo guardar: " + e.getMessage());
        }
    }

    private void modificar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un tipo de vehículo.");
            return;
        }

        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre del tipo de vehículo.");
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            TipoVehiculo tipo = new TipoVehiculo(id, nombre);
            modelo.actualizar(tipo);

            vista.mostrarMensaje("Tipo de vehículo modificado correctamente.");
            vista.limpiar();
            cargarTipos();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo modificar: " + e.getMessage());
        }
    }

    private void eliminar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un tipo de vehículo.");
            return;
        }

        if (!vista.confirmarEliminacion()) {
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            modelo.eliminar(id);

            vista.mostrarMensaje("Tipo de vehículo eliminado correctamente.");
            vista.limpiar();
            cargarTipos();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo eliminar. Comprueba que ningún vehículo utilice este tipo.\n"
                + e.getMessage()
            );
        }
    }

    private void seleccionarTipo() {
        int fila = vista.tabla.getSelectedRow();

        if (fila != -1) {
            vista.txtNombre.setText(
                vista.tabla.getValueAt(fila, 1).toString()
            );
        }
    }
}

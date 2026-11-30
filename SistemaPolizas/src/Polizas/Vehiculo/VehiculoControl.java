
package Polizas.Vehiculo;

import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class VehiculoControl {

    private VehiculoVista vista;
    private VehiculoModelo modelo;

    public VehiculoControl(VehiculoVista vista) {

        this.vista = vista;
        this.modelo = new VehiculoModelo();

        cargarVehiculos();

        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnModificar().addActionListener(e -> modificar());
        vista.getBtnEliminar().addActionListener(e -> eliminar());
        vista.getBtnLimpiar().addActionListener(e -> vista.limpiarCampos());

        vista.getTablaVehiculos().getSelectionModel()
                .addListSelectionListener(e -> seleccionarVehiculo());
    }

    // CONSULTAR VEHÍCULOS
    private void cargarVehiculos() {

        try {

            ArrayList<Vehiculo> vehiculos = modelo.listar();

            DefaultTableModel tabla = vista.getModeloTabla();
            tabla.setRowCount(0);

            for (Vehiculo vehiculo : vehiculos) {

                tabla.addRow(new Object[]{
                    vehiculo.getIdVehiculo(),
                    vehiculo.getNumeroSerie(),
                    vehiculo.getPlacas(),
                    vehiculo.getAnio(),
                    vehiculo.getUso(),
                    vehiculo.getIdCliente(),
                    vehiculo.getIdModelo(),
                    vehiculo.getIdTipoVehiculo()
                });
            }

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudieron cargar los vehículos: "
                    + e.getMessage()
            );
        }
    }

    // REGISTRAR VEHÍCULO
    private void guardar() {

        if (!validarCampos()) {
            return;
        }

        try {

            Vehiculo vehiculo = obtenerDatosFormulario();

            modelo.insertar(vehiculo);

            vista.mostrarMensaje(
                    "Vehículo registrado correctamente."
            );

            vista.limpiarCampos();
            cargarVehiculos();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo registrar el vehículo: "
                    + e.getMessage()
            );
        }
    }

    // MODIFICAR VEHÍCULO
    private void modificar() {

        int fila = vista.getTablaVehiculos().getSelectedRow();

        if (fila == -1) {

            vista.mostrarError(
                    "Selecciona un vehículo de la tabla."
            );

            return;
        }

        if (!validarCampos()) {
            return;
        }

        try {

            int idVehiculo = (int) vista.getModeloTabla()
                    .getValueAt(fila, 0);

            Vehiculo vehiculo = obtenerDatosFormulario();

            vehiculo.setIdVehiculo(idVehiculo);

            modelo.actualizar(vehiculo);

            vista.mostrarMensaje(
                    "Vehículo actualizado correctamente."
            );

            vista.limpiarCampos();
            cargarVehiculos();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo modificar el vehículo: "
                    + e.getMessage()
            );
        }
    }

    // ELIMINAR VEHÍCULO
    private void eliminar() {

        int fila = vista.getTablaVehiculos().getSelectedRow();

        if (fila == -1) {

            vista.mostrarError(
                    "Selecciona un vehículo de la tabla."
            );

            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                vista,
                "¿Deseas eliminar este vehículo?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int idVehiculo = (int) vista.getModeloTabla()
                    .getValueAt(fila, 0);

            modelo.eliminar(idVehiculo);

            vista.mostrarMensaje(
                    "Vehículo eliminado correctamente."
            );

            vista.limpiarCampos();
            cargarVehiculos();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo eliminar el vehículo. "
                    + "Es posible que tenga pólizas asociadas.\n"
                    + e.getMessage()
            );
        }
    }

    // SELECCIONAR VEHÍCULO
    private void seleccionarVehiculo() {

        int fila = vista.getTablaVehiculos().getSelectedRow();

        if (fila == -1) {
            return;
        }

        int idVehiculo = (int) vista.getModeloTabla()
                .getValueAt(fila, 0);

        try {

            ArrayList<Vehiculo> vehiculos = modelo.listar();

            for (Vehiculo vehiculo : vehiculos) {

                if (vehiculo.getIdVehiculo() == idVehiculo) {

                    vista.llenarCampos(vehiculo);
                    break;
                }
            }

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo seleccionar el vehículo: "
                    + e.getMessage()
            );
        }
    }

    // VALIDAR CAMPOS
    private boolean validarCampos() {

        if (vista.getNumeroSerie().isEmpty()
                || vista.getPlacas().isEmpty()
                || vista.getAnio().isEmpty()
                || vista.getUso().isEmpty()
                || vista.getIdCliente().isEmpty()
                || vista.getIdModelo().isEmpty()
                || vista.getIdTipoVehiculo().isEmpty()) {

            vista.mostrarError(
                    "Todos los campos son obligatorios."
            );

            return false;
        }

        try {

            int anio = Integer.parseInt(vista.getAnio());

            if (anio < 1886 || anio > 2155) {

                vista.mostrarError(
                        "Introduce un año válido."
                );

                return false;
            }

            int idCliente = Integer.parseInt(vista.getIdCliente());
            int idModelo = Integer.parseInt(vista.getIdModelo());
            int idTipo = Integer.parseInt(vista.getIdTipoVehiculo());

            if (idCliente <= 0 || idModelo <= 0 || idTipo <= 0) {

                vista.mostrarError(
                        "Los identificadores deben ser mayores que cero."
                );

                return false;
            }

        } catch (NumberFormatException e) {

            vista.mostrarError(
                    "El año y los identificadores deben ser números enteros."
            );

            return false;
        }

        return true;
    }

    // OBTENER DATOS DEL FORMULARIO
    private Vehiculo obtenerDatosFormulario() {

        Vehiculo vehiculo = new Vehiculo();

        vehiculo.setNumeroSerie(vista.getNumeroSerie());
        vehiculo.setPlacas(vista.getPlacas());
        vehiculo.setAnio(Integer.parseInt(vista.getAnio()));
        vehiculo.setUso(vista.getUso());
        vehiculo.setIdCliente(Integer.parseInt(vista.getIdCliente()));
        vehiculo.setIdModelo(Integer.parseInt(vista.getIdModelo()));
        vehiculo.setIdTipoVehiculo(
                Integer.parseInt(vista.getIdTipoVehiculo())
        );

        return vehiculo;
    }
}

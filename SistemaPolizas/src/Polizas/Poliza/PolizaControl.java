
package Polizas.Poliza;

import java.sql.Date;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PolizaControl {

    private PolizaVista vista;
    private PolizaModelo modelo;

    public PolizaControl(PolizaVista vista) {

        this.vista = vista;
        this.modelo = new PolizaModelo();

        cargarPolizas();

        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnModificar().addActionListener(e -> modificar());
        vista.getBtnEliminar().addActionListener(e -> eliminar());
        vista.getBtnLimpiar().addActionListener(e -> vista.limpiarCampos());

        vista.getTablaPolizas().getSelectionModel()
                .addListSelectionListener(e -> seleccionarPoliza());
    }

    // CONSULTAR PÓLIZAS
    private void cargarPolizas() {

        try {

            ArrayList<Poliza> polizas = modelo.listar();

            DefaultTableModel tabla = vista.getModeloTabla();
            tabla.setRowCount(0);

            for (Poliza poliza : polizas) {

                tabla.addRow(new Object[]{
                    poliza.getIdPoliza(),
                    poliza.getNumeroPoliza(),
                    poliza.getFechaEmision(),
                    poliza.getFechaInicio(),
                    poliza.getFechaFin(),
                    poliza.getEstado(),
                    poliza.getPrimaTotal(),
                    poliza.getIdCliente(),
                    poliza.getIdVehiculo(),
                    poliza.getIdAseguradora(),
                    poliza.getIdAgente()
                });
            }

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudieron cargar las pólizas: "
                    + e.getMessage()
            );
        }
    }

    // REGISTRAR PÓLIZA
    private void guardar() {

        if (!validarCampos()) {
            return;
        }

        try {

            Poliza poliza = obtenerDatosFormulario();

            modelo.insertar(poliza);

            vista.mostrarMensaje(
                    "Póliza registrada correctamente."
            );

            vista.limpiarCampos();
            cargarPolizas();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo registrar la póliza: "
                    + e.getMessage()
            );
        }
    }

    // MODIFICAR PÓLIZA
    private void modificar() {

        int fila = vista.getTablaPolizas().getSelectedRow();

        if (fila == -1) {

            vista.mostrarError(
                    "Selecciona una póliza de la tabla."
            );

            return;
        }

        if (!validarCampos()) {
            return;
        }

        try {

            int idPoliza = (int) vista.getModeloTabla()
                    .getValueAt(fila, 0);

            Poliza poliza = obtenerDatosFormulario();
            poliza.setIdPoliza(idPoliza);

            modelo.actualizar(poliza);

            vista.mostrarMensaje(
                    "Póliza actualizada correctamente."
            );

            vista.limpiarCampos();
            cargarPolizas();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo modificar la póliza: "
                    + e.getMessage()
            );
        }
    }

    // ELIMINAR PÓLIZA
    private void eliminar() {

        int fila = vista.getTablaPolizas().getSelectedRow();

        if (fila == -1) {

            vista.mostrarError(
                    "Selecciona una póliza de la tabla."
            );

            return;
        }

        int respuesta = JOptionPane.showConfirmDialog(
                vista,
                "¿Deseas eliminar esta póliza?",
                "Confirmar eliminación",
                JOptionPane.YES_NO_OPTION
        );

        if (respuesta != JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int idPoliza = (int) vista.getModeloTabla()
                    .getValueAt(fila, 0);

            modelo.eliminar(idPoliza);

            vista.mostrarMensaje(
                    "Póliza eliminada correctamente."
            );

            vista.limpiarCampos();
            cargarPolizas();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo eliminar la póliza. "
                    + "Es posible que tenga pagos o coberturas asociadas.\n"
                    + e.getMessage()
            );
        }
    }

    // SELECCIONAR PÓLIZA
    private void seleccionarPoliza() {

        int fila = vista.getTablaPolizas().getSelectedRow();

        if (fila == -1) {
            return;
        }

        int idPoliza = (int) vista.getModeloTabla()
                .getValueAt(fila, 0);

        try {

            ArrayList<Poliza> polizas = modelo.listar();

            for (Poliza poliza : polizas) {

                if (poliza.getIdPoliza() == idPoliza) {

                    vista.llenarCampos(poliza);
                    break;
                }
            }

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo seleccionar la póliza: "
                    + e.getMessage()
            );
        }
    }

    // VALIDAR CAMPOS
    private boolean validarCampos() {

        if (vista.getNumero().isEmpty()
                || vista.getFechaEmision().isEmpty()
                || vista.getFechaInicio().isEmpty()
                || vista.getFechaFin().isEmpty()
                || vista.getPrima().isEmpty()
                || vista.getIdCliente().isEmpty()
                || vista.getIdVehiculo().isEmpty()
                || vista.getIdAseguradora().isEmpty()
                || vista.getIdAgente().isEmpty()) {

            vista.mostrarError(
                    "Todos los campos son obligatorios."
            );

            return false;
        }

        try {

            Date fechaEmision = Date.valueOf(vista.getFechaEmision());
            Date fechaInicio = Date.valueOf(vista.getFechaInicio());
            Date fechaFin = Date.valueOf(vista.getFechaFin());

            if (fechaInicio.after(fechaFin)) {

                vista.mostrarError(
                        "La fecha de inicio no puede ser posterior "
                        + "a la fecha de fin."
                );

                return false;
            }

            if (fechaEmision.after(fechaInicio)) {

                vista.mostrarError(
                        "La fecha de emisión no puede ser posterior "
                        + "a la fecha de inicio."
                );

                return false;
            }

            double prima = Double.parseDouble(vista.getPrima());

            if (!Double.isFinite(prima) || prima <= 0) {

                vista.mostrarError(
                        "La prima debe ser un número mayor que cero."
                );

                return false;
            }

            int idCliente = Integer.parseInt(vista.getIdCliente());
            int idVehiculo = Integer.parseInt(vista.getIdVehiculo());
            int idAseguradora = Integer.parseInt(vista.getIdAseguradora());
            int idAgente = Integer.parseInt(vista.getIdAgente());

            if (idCliente <= 0 || idVehiculo <= 0
                    || idAseguradora <= 0 || idAgente <= 0) {

                vista.mostrarError(
                        "Los identificadores deben ser mayores que cero."
                );

                return false;
            }

        } catch (IllegalArgumentException e) {

            vista.mostrarError(
                    "Verifica las fechas, la prima y los identificadores. "
                    + "Las fechas deben usar AAAA-MM-DD y los "
                    + "identificadores deben ser números enteros."
            );

            return false;
        }

        return true;
    }

    // OBTENER DATOS DEL FORMULARIO
    private Poliza obtenerDatosFormulario() {

        Poliza poliza = new Poliza();

        poliza.setNumeroPoliza(vista.getNumero());
        poliza.setFechaEmision(Date.valueOf(vista.getFechaEmision()));
        poliza.setFechaInicio(Date.valueOf(vista.getFechaInicio()));
        poliza.setFechaFin(Date.valueOf(vista.getFechaFin()));
        poliza.setEstado(vista.getEstado());
        poliza.setPrimaTotal(Double.parseDouble(vista.getPrima()));
        poliza.setIdCliente(Integer.parseInt(vista.getIdCliente()));
        poliza.setIdVehiculo(Integer.parseInt(vista.getIdVehiculo()));
        poliza.setIdAseguradora(
                Integer.parseInt(vista.getIdAseguradora())
        );
        poliza.setIdAgente(Integer.parseInt(vista.getIdAgente()));

        return poliza;
    }
}

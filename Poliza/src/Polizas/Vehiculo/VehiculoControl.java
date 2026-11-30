package Polizas.Vehiculo;

import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

/** Controlador Swing que conecta eventos de vista con el servicio. */
public class VehiculoControl {
    private final VehiculoVista vista;
    private final VehiculoServicio servicio;
    private ArrayList<Vehiculo> vehiculosActuales = new ArrayList<>();

    public VehiculoControl(VehiculoVista vista) {
        this.vista = vista;
        this.servicio = new VehiculoServicio();
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnModificar().addActionListener(e -> modificar());
        vista.getBtnEliminar().addActionListener(e -> darDeBaja());
        vista.getBtnLimpiar().addActionListener(e -> vista.limpiarCampos());
        vista.getTablaVehiculos().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionarVehiculo();
        });
        cargarVehiculos();
    }

    private void cargarVehiculos() {
        try {
            vehiculosActuales = servicio.listar();
            DefaultTableModel tabla = vista.getModeloTabla();
            tabla.setRowCount(0);
            for (Vehiculo v : vehiculosActuales) {
                tabla.addRow(new Object[]{
                    v.getIdVehiculo(), v.getNumeroSerie(), v.getPlaca(),
                    v.getMotor(), v.getUso(), v.getNumeroAsientos(),
                    v.getIdModelo(), v.getIdTipo()
                });
            }
        } catch (SQLException | IllegalStateException e) {
            vista.mostrarError("No se pudieron cargar los vehículos: " + e.getMessage());
        }
    }

    private void guardar() {
        try {
            Vehiculo v = leerFormulario();
            servicio.registrar(v);
            vista.mostrarMensaje("Vehículo registrado correctamente.");
            vista.limpiarCampos();
            cargarVehiculos();
        } catch (SQLException | IllegalArgumentException | IllegalStateException e) {
            vista.mostrarError("No se pudo registrar: " + mensajeError(e));
        }
    }

    private void modificar() {
        Integer id = idSeleccionado();
        if (id == null) return;
        try {
            Vehiculo v = leerFormulario();
            v.setIdVehiculo(id);
            servicio.actualizar(v);
            vista.mostrarMensaje("Vehículo actualizado correctamente.");
            vista.limpiarCampos();
            cargarVehiculos();
        } catch (SQLException | IllegalArgumentException | IllegalStateException e) {
            vista.mostrarError("No se pudo modificar: " + mensajeError(e));
        }
    }

    private void darDeBaja() {
        Integer id = idSeleccionado();
        if (id == null) return;
        int respuesta = JOptionPane.showConfirmDialog(vista,
                "¿Dar de baja el vehículo sin borrar su historial?", "Confirmar baja",
                JOptionPane.YES_NO_OPTION);
        if (respuesta != JOptionPane.YES_OPTION) return;
        try {
            servicio.darDeBaja(id);
            vista.mostrarMensaje("Vehículo dado de baja correctamente.");
            vista.limpiarCampos();
            cargarVehiculos();
        } catch (SQLException | IllegalArgumentException | IllegalStateException e) {
            vista.mostrarError("No se pudo dar de baja: " + mensajeError(e));
        }
    }

    private Integer idSeleccionado() {
        int filaVista = vista.getTablaVehiculos().getSelectedRow();
        if (filaVista < 0) {
            vista.mostrarError("Selecciona un vehículo de la tabla.");
            return null;
        }
        int filaModelo = vista.getTablaVehiculos().convertRowIndexToModel(filaVista);
        return ((Number) vista.getModeloTabla().getValueAt(filaModelo, 0)).intValue();
    }

    private void seleccionarVehiculo() {
        int filaVista = vista.getTablaVehiculos().getSelectedRow();
        if (filaVista < 0) return;
        int filaModelo = vista.getTablaVehiculos().convertRowIndexToModel(filaVista);
        int id = ((Number) vista.getModeloTabla().getValueAt(filaModelo, 0)).intValue();
        for (Vehiculo v : vehiculosActuales) {
            if (v.getIdVehiculo() == id) {
                vista.llenarCampos(v);
                break;
            }
        }
    }

    private Vehiculo leerFormulario() {
        Vehiculo v = new Vehiculo();
        v.setNumeroSerie(vista.getNumeroSerie());
        v.setPlaca(vista.getPlaca());
        v.setMotor(vista.getMotor());
        v.setUso(vista.getUso());
        try {
            v.setIdModelo(Integer.parseInt(vista.getIdModelo()));
            v.setIdTipo(Integer.parseInt(vista.getIdTipo()));
            String asientos = vista.getNumeroAsientos();
            v.setNumeroAsientos(asientos.isEmpty() ? null : Integer.parseInt(asientos));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("ID modelo, ID tipo y asientos deben ser números enteros válidos.");
        }
        return v;
    }

    private String mensajeError(Exception e) {
        if (e instanceof SQLException) {
            SQLException sql = (SQLException) e;
            if (sql.getErrorCode() == 1062) {
                return "La placa o el número de serie ya están registrados (valor duplicado).";
            }
            if (sql.getErrorCode() == 1452) {
                return "El modelo o tipo seleccionado no existe en sus catálogos.";
            }
        }
        return e.getMessage();
    }
}

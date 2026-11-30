package Polizas.Cliente;

import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;

/** Presentación: delega validaciones al servicio y persistencia al DAO. */
public class ClienteControl {
    private final ClienteVista vista;
    private final ClienteServicio servicio = new ClienteServicio();
    private ArrayList<Cliente> clientes = new ArrayList<>();

    public ClienteControl(ClienteVista vista) {
        this.vista = vista;
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnModificar().addActionListener(e -> modificar());
        vista.getBtnEliminar().addActionListener(e -> eliminar());
        vista.getBtnLimpiar().addActionListener(e -> vista.limpiarCampos());
        vista.getTablaClientes().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionarCliente();
        });
        cargarClientes();
    }

    private void cargarClientes() {
        try {
            clientes = servicio.listar();
            DefaultTableModel tabla = vista.getModeloTabla();
            tabla.setRowCount(0);
            for (Cliente c : clientes) {
                tabla.addRow(new Object[]{c.getIdCliente(), c.getNombre(), c.getApellidoPaterno(),
                    c.getApellidoMaterno(), c.getNumeroIne(), c.getTelefono(), c.getEmail()});
            }
        } catch (SQLException | IllegalStateException ex) {
            vista.mostrarError("Error al cargar clientes: " + ex.getMessage());
        }
    }

    private Cliente seleccionado() {
        JTable tabla = vista.getTablaClientes();
        int filaVista = tabla.getSelectedRow();
        if (filaVista < 0) throw new IllegalArgumentException("Selecciona un cliente de la tabla.");
        int filaModelo = tabla.convertRowIndexToModel(filaVista);
        int id = ((Number) vista.getModeloTabla().getValueAt(filaModelo, 0)).intValue();
        for (Cliente c : clientes) if (c.getIdCliente() == id) return c;
        throw new IllegalArgumentException("El cliente seleccionado ya no está disponible.");
    }

    private void guardar() {
        try {
            servicio.registrar(vista.leerFormulario());
            vista.mostrarMensaje("Cliente registrado correctamente.");
            vista.limpiarCampos();
            cargarClientes();
        } catch (SQLException | IllegalArgumentException | IllegalStateException ex) {
            vista.mostrarError(mensajeError(ex));
        }
    }

    private void modificar() {
        try {
            int id = seleccionado().getIdCliente();
            Cliente c = vista.leerFormulario();
            c.setIdCliente(id);
            if (!servicio.actualizar(c)) throw new SQLException("El cliente no existe o está inactivo.");
            vista.mostrarMensaje("Cliente actualizado correctamente.");
            vista.limpiarCampos();
            cargarClientes();
        } catch (SQLException | IllegalArgumentException | IllegalStateException ex) {
            vista.mostrarError(mensajeError(ex));
        }
    }

    private void eliminar() {
        try {
            Cliente c = seleccionado();
            int confirmacion = JOptionPane.showConfirmDialog(vista,
                    "¿Deseas dar de baja a este cliente? Su historial se conservará.",
                    "Confirmar baja", JOptionPane.YES_NO_OPTION);
            if (confirmacion != JOptionPane.YES_OPTION) return;
            if (!servicio.darDeBaja(c.getIdCliente())) {
                throw new SQLException("El cliente no existe o ya estaba inactivo.");
            }
            vista.mostrarMensaje("Cliente dado de baja correctamente.");
            vista.limpiarCampos();
            cargarClientes();
        } catch (SQLException | IllegalArgumentException | IllegalStateException ex) {
            vista.mostrarError(mensajeError(ex));
        }
    }

    private void seleccionarCliente() {
        try {
            JTable tabla = vista.getTablaClientes();
            if (tabla.getSelectedRow() >= 0) vista.llenarCampos(seleccionado());
        } catch (IllegalArgumentException ex) {
            vista.mostrarError(ex.getMessage());
        }
    }

    private String mensajeError(Exception ex) {
        if (ex instanceof SQLException) {
            SQLException sql = (SQLException) ex;
            if ("23000".equals(sql.getSQLState())) {
                return "El número de INE o correo ya está registrado. Comprueba esos campos.";
            }
        }
        return ex.getMessage();
    }
}

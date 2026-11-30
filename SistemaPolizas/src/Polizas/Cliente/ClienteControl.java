
package Polizas.Cliente;

import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.table.DefaultTableModel;

public class ClienteControl {

    private ClienteVista vista;
    private ClienteModelo modelo;

    public ClienteControl(ClienteVista vista) {

        this.vista = vista;
        this.modelo = new ClienteModelo();

        cargarClientes();

        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnModificar().addActionListener(e -> modificar());
        vista.getBtnEliminar().addActionListener(e -> eliminar());
        vista.getBtnLimpiar().addActionListener(e -> vista.limpiarCampos());

        vista.getTablaClientes().getSelectionModel()
                .addListSelectionListener(e -> seleccionarCliente());
    }

    // CONSULTAR CLIENTES
    private void cargarClientes() {

        try {

            ArrayList<Cliente> clientes = modelo.listar();

            DefaultTableModel tabla = vista.getModeloTabla();
            tabla.setRowCount(0);

            for (Cliente cliente : clientes) {

                tabla.addRow(new Object[]{
                    cliente.getIdCliente(),
                    cliente.getNombre(),
                    cliente.getApellidos(),
                    cliente.getTelefono(),
                    cliente.getCorreo(),
                    cliente.getIdDomicilio()
                });
            }

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudieron cargar los clientes: " + e.getMessage()
            );
        }
    }

    // GUARDAR CLIENTE
    private void guardar() {

        if (!validarCampos()) {
            return;
        }

        try {

            Cliente cliente = obtenerDatosFormulario();

            modelo.insertar(cliente);

            vista.mostrarMensaje("Cliente registrado correctamente.");

            vista.limpiarCampos();
            cargarClientes();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo registrar el cliente: " + e.getMessage()
            );
        }
    }

    // MODIFICAR CLIENTE
    private void modificar() {

        int fila = vista.getTablaClientes().getSelectedRow();

        if (fila == -1) {

            vista.mostrarError("Selecciona un cliente de la tabla.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        try {

            int idCliente = (int) vista.getModeloTabla()
                    .getValueAt(fila, 0);

            Cliente cliente = obtenerDatosFormulario();
            cliente.setIdCliente(idCliente);

            modelo.actualizar(cliente);

            vista.mostrarMensaje("Cliente actualizado correctamente.");

            vista.limpiarCampos();
            cargarClientes();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo modificar el cliente: " + e.getMessage()
            );
        }
    }

    // ELIMINAR CLIENTE
    private void eliminar() {

        int fila = vista.getTablaClientes().getSelectedRow();

        if (fila == -1) {

            vista.mostrarError("Selecciona un cliente de la tabla.");
            return;
        }

        int respuesta = javax.swing.JOptionPane.showConfirmDialog(
                vista,
                "¿Deseas eliminar este cliente?",
                "Confirmar eliminación",
                javax.swing.JOptionPane.YES_NO_OPTION
        );

        if (respuesta != javax.swing.JOptionPane.YES_OPTION) {
            return;
        }

        try {

            int idCliente = (int) vista.getModeloTabla()
                    .getValueAt(fila, 0);

            modelo.eliminar(idCliente);

            vista.mostrarMensaje("Cliente eliminado correctamente.");

            vista.limpiarCampos();
            cargarClientes();

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo eliminar el cliente. "
                    + "Es posible que tenga vehículos o pólizas asociadas.\n"
                    + e.getMessage()
            );
        }
    }

    // SELECCIONAR CLIENTE DE LA TABLA
    private void seleccionarCliente() {

        int fila = vista.getTablaClientes().getSelectedRow();

        if (fila == -1) {
            return;
        }

        int idCliente = (int) vista.getModeloTabla()
                .getValueAt(fila, 0);

        try {

            ArrayList<Cliente> clientes = modelo.listar();

            for (Cliente cliente : clientes) {

                if (cliente.getIdCliente() == idCliente) {

                    vista.llenarCampos(cliente);
                    break;
                }
            }

        } catch (SQLException e) {

            vista.mostrarError(
                    "No se pudo seleccionar el cliente: " + e.getMessage()
            );
        }
    }

    // VALIDAR CAMPOS
    private boolean validarCampos() {

        if (vista.getNombre().isEmpty()
                || vista.getApellidos().isEmpty()
                || vista.getTelefono().isEmpty()) {

            vista.mostrarError(
                    "Nombre, apellidos y teléfono son obligatorios."
            );

            return false;
        }

        if (!vista.getDomicilio().isEmpty()) {

            try {

                int domicilio = Integer.parseInt(vista.getDomicilio());

                if (domicilio <= 0) {
                    vista.mostrarError(
                            "El ID del domicilio debe ser mayor que cero."
                    );
                    return false;
                }

            } catch (NumberFormatException e) {

                vista.mostrarError(
                        "El ID del domicilio debe ser un número entero."
                );

                return false;
            }
        }

        return true;
    }

    // OBTENER DATOS DEL FORMULARIO
    private Cliente obtenerDatosFormulario() {

        Cliente cliente = new Cliente();

        cliente.setNombre(vista.getNombre());
        cliente.setApellidos(vista.getApellidos());
        cliente.setTelefono(vista.getTelefono());

        String correo = vista.getCorreo();

        if (correo.isEmpty()) {
            cliente.setCorreo(null);
        } else {
            cliente.setCorreo(correo);
        }

        String domicilio = vista.getDomicilio();

        if (domicilio.isEmpty()) {
            cliente.setIdDomicilio(null);
        } else {
            cliente.setIdDomicilio(Integer.parseInt(domicilio));
        }

        return cliente;
    }
}

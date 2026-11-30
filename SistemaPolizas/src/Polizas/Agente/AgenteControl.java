
package Polizas.Agente;

import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class AgenteControl {

    private AgenteVista vista;
    private AgenteModelo modelo;

    public AgenteControl(AgenteVista vista) {
        this.vista = vista;
        this.modelo = new AgenteModelo();

        cargarAgentes();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarAgente();
            }
        });
    }

    private void cargarAgentes() {
        try {
            List<Agente> lista = modelo.listar();

            DefaultTableModel tabla =
                (DefaultTableModel) vista.tabla.getModel();

            tabla.setRowCount(0);

            for (Agente a : lista) {
                tabla.addRow(new Object[]{
                    a.getIdAgente(),
                    a.getNombre(),
                    a.getTelefono(),
                    a.getCorreo(),
                    a.getTipoAgente(),
                    a.getIdDespacho()
                });
            }

        } catch (SQLException e) {
            vista.mostrarMensaje("Error al cargar agentes: " + e.getMessage());
        }
    }

    private void guardar() {
        if (!validarCampos()) {
            return;
        }

        try {
            Agente a = obtenerDatos();
            modelo.insertar(a);

            vista.mostrarMensaje("Agente registrado correctamente.");
            vista.limpiar();
            cargarAgentes();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo guardar: " + e.getMessage());
        }
    }

    private void modificar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un agente.");
            return;
        }

        if (!validarCampos()) {
            return;
        }

        try {
            Agente a = obtenerDatos();
            a.setIdAgente((int) vista.tabla.getValueAt(fila, 0));

            modelo.actualizar(a);

            vista.mostrarMensaje("Agente modificado correctamente.");
            vista.limpiar();
            cargarAgentes();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo modificar: " + e.getMessage());
        }
    }

    private void eliminar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un agente.");
            return;
        }

        if (!vista.confirmarEliminacion()) {
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            modelo.eliminar(id);

            vista.mostrarMensaje("Agente eliminado correctamente.");
            vista.limpiar();
            cargarAgentes();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo eliminar. Comprueba que ninguna póliza utilice este agente.\n"
                + e.getMessage()
            );
        }
    }

    private boolean validarCampos() {
        if (vista.getNombre().isEmpty() || vista.getIdDespacho().isEmpty()) {
            vista.mostrarMensaje("Completa el nombre y el ID del despacho.");
            return false;
        }

        if (!vista.getCorreo().isEmpty()
                && !vista.getCorreo().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
            vista.mostrarMensaje("Escribe un correo electrónico válido.");
            return false;
        }

        try {
            int idDespacho = Integer.parseInt(vista.getIdDespacho());

            if (idDespacho <= 0) {
                vista.mostrarMensaje("El ID del despacho debe ser positivo.");
                return false;
            }

        } catch (NumberFormatException e) {
            vista.mostrarMensaje("El ID del despacho debe ser un número entero.");
            return false;
        }

        return true;
    }

    private Agente obtenerDatos() {
        Agente a = new Agente();

        a.setNombre(vista.getNombre());
        a.setTelefono(
            vista.getTelefono().isEmpty() ? null : vista.getTelefono()
        );
        a.setCorreo(
            vista.getCorreo().isEmpty() ? null : vista.getCorreo()
        );
        a.setTipoAgente(vista.getTipo());
        a.setIdDespacho(Integer.parseInt(vista.getIdDespacho()));

        return a;
    }

    private void seleccionarAgente() {
        int fila = vista.tabla.getSelectedRow();

        if (fila != -1) {
            vista.txtNombre.setText(
                vista.tabla.getValueAt(fila, 1).toString()
            );

            Object telefono = vista.tabla.getValueAt(fila, 2);
            vista.txtTelefono.setText(
                telefono == null ? "" : telefono.toString()
            );

            Object correo = vista.tabla.getValueAt(fila, 3);
            vista.txtCorreo.setText(
                correo == null ? "" : correo.toString()
            );

            vista.cmbTipo.setSelectedItem(
                vista.tabla.getValueAt(fila, 4).toString()
            );

            vista.txtIdDespacho.setText(
                vista.tabla.getValueAt(fila, 5).toString()
            );
        }
    }
}

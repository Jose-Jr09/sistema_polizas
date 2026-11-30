
package Polizas.Aseguradora;

import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class AseguradoraControl {

    private AseguradoraVista vista;
    private AseguradoraModelo modelo;

    public AseguradoraControl(AseguradoraVista vista) {
        this.vista = vista;
        this.modelo = new AseguradoraModelo();

        cargarAseguradoras();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarAseguradora();
            }
        });
    }

    private void cargarAseguradoras() {
        try {
            List<Aseguradora> lista = modelo.listar();

            DefaultTableModel tabla =
                (DefaultTableModel) vista.tabla.getModel();

            tabla.setRowCount(0);

            for (Aseguradora a : lista) {
                tabla.addRow(new Object[]{
                    a.getIdAseguradora(),
                    a.getNombre(),
                    a.getTelefono()
                });
            }

        } catch (SQLException e) {
            vista.mostrarMensaje("Error al cargar aseguradoras: " + e.getMessage());
        }
    }

    private void guardar() {
        String nombre = vista.getNombre();
        String telefono = vista.getTelefono();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre de la aseguradora.");
            return;
        }

        try {
            Aseguradora a = new Aseguradora();
            a.setNombre(nombre);
            a.setTelefono(telefono.isEmpty() ? null : telefono);

            modelo.insertar(a);

            vista.mostrarMensaje("Aseguradora registrada correctamente.");
            vista.limpiar();
            cargarAseguradoras();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo guardar: " + e.getMessage());
        }
    }

    private void modificar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona una aseguradora.");
            return;
        }

        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre de la aseguradora.");
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            Aseguradora a = new Aseguradora(
                id,
                nombre,
                vista.getTelefono().isEmpty() ? null : vista.getTelefono()
            );

            modelo.actualizar(a);

            vista.mostrarMensaje("Aseguradora modificada correctamente.");
            vista.limpiar();
            cargarAseguradoras();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo modificar: " + e.getMessage());
        }
    }

    private void eliminar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona una aseguradora.");
            return;
        }

        if (!vista.confirmarEliminacion()) {
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            modelo.eliminar(id);

            vista.mostrarMensaje("Aseguradora eliminada correctamente.");
            vista.limpiar();
            cargarAseguradoras();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo eliminar. Comprueba que ninguna póliza utilice esta aseguradora.\n"
                + e.getMessage()
            );
        }
    }

    private void seleccionarAseguradora() {
        int fila = vista.tabla.getSelectedRow();

        if (fila != -1) {
            vista.txtNombre.setText(
                vista.tabla.getValueAt(fila, 1).toString()
            );

            Object telefono = vista.tabla.getValueAt(fila, 2);

            vista.txtTelefono.setText(
                telefono == null ? "" : telefono.toString()
            );
        }
    }
}

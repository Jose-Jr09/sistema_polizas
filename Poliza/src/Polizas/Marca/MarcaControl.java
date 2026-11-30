
package Polizas.Marca;

import java.sql.SQLException;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class MarcaControl {

    private MarcaVista vista;
    private MarcaModelo modelo;

    public MarcaControl(MarcaVista vista) {
        this.vista = vista;
        this.modelo = new MarcaModelo();

        cargarMarcas();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarMarca();
            }
        });
    }

    private void cargarMarcas() {
        try {
            List<Marca> marcas = modelo.listar();

            DefaultTableModel tabla =
                (DefaultTableModel) vista.tabla.getModel();

            tabla.setRowCount(0);

            for (Marca marca : marcas) {
                tabla.addRow(new Object[]{
                    marca.getIdMarca(),
                    marca.getNombre()
                });
            }

        } catch (SQLException e) {
            vista.mostrarMensaje("Error al cargar marcas: " + e.getMessage());
        }
    }

    private void guardar() {
        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre de la marca.");
            return;
        }

        try {
            Marca marca = new Marca();
            marca.setNombre(nombre);

            modelo.insertar(marca);

            vista.mostrarMensaje("Marca registrada correctamente.");
            vista.limpiar();
            cargarMarcas();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo guardar la marca: " + e.getMessage());
        }
    }

    private void modificar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona una marca de la tabla.");
            return;
        }

        String nombre = vista.getNombre();

        if (nombre.isEmpty()) {
            vista.mostrarMensaje("Escribe el nombre de la marca.");
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            Marca marca = new Marca(id, nombre);
            modelo.actualizar(marca);

            vista.mostrarMensaje("Marca modificada correctamente.");
            vista.limpiar();
            cargarMarcas();

        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo modificar la marca: " + e.getMessage());
        }
    }

    private void eliminar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona una marca de la tabla.");
            return;
        }

        if (!vista.confirmarEliminacion()) {
            return;
        }

        try {
            int id = (int) vista.tabla.getValueAt(fila, 0);

            modelo.eliminar(id);

            vista.mostrarMensaje("Marca eliminada correctamente.");
            vista.limpiar();
            cargarMarcas();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo eliminar. Comprueba que ningún modelo utilice esta marca.\n"
                + e.getMessage()
            );
        }
    }

    private void seleccionarMarca() {
        int fila = vista.tabla.getSelectedRow();

        if (fila != -1) {
            vista.txtNombre.setText(
                vista.tabla.getValueAt(fila, 1).toString()
            );
        }
    }
}

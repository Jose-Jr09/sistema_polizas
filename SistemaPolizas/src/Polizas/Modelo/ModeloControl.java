
package Polizas.Modelo;

import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class ModeloControl {

    private ModeloVista vista;
    private ModeloModelo modelo;

    public ModeloControl(ModeloVista vista) {
        this.vista = vista;
        this.modelo = new ModeloModelo();

        cargarModelos();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());

        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) {
                seleccionarModelo();
            }
        });
    }

    private void cargarModelos() {
        try {
            List<Modelo> modelos = modelo.listar();

            DefaultTableModel tabla =
                (DefaultTableModel) vista.tabla.getModel();

            tabla.setRowCount(0);

            for (Modelo m : modelos) {
                tabla.addRow(new Object[]{
                    m.getIdModelo(),
                    m.getNombre(),
                    m.getIdMarca()
                });
            }

        } catch (SQLException e) {
            vista.mostrarMensaje("Error al cargar modelos: " + e.getMessage());
        }
    }

    private void guardar() {
        String nombre = vista.getNombre();
        String idMarcaTexto = vista.getIdMarca();

        if (nombre.isEmpty() || idMarcaTexto.isEmpty()) {
            vista.mostrarMensaje("Completa todos los campos.");
            return;
        }

        try {
            int idMarca = Integer.parseInt(idMarcaTexto);

            if (idMarca <= 0) {
                vista.mostrarMensaje("El ID de marca debe ser positivo.");
                return;
            }

            Modelo m = new Modelo();
            m.setNombre(nombre);
            m.setIdMarca(idMarca);

            modelo.insertar(m);

            vista.mostrarMensaje("Modelo registrado correctamente.");
            vista.limpiar();
            cargarModelos();

        } catch (NumberFormatException e) {
            vista.mostrarMensaje("El ID de marca debe ser un número entero.");
        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo guardar. Verifica que la marca exista.\n" + e.getMessage()
            );
        }
    }

    private void modificar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un modelo de la tabla.");
            return;
        }

        String nombre = vista.getNombre();
        String idMarcaTexto = vista.getIdMarca();

        if (nombre.isEmpty() || idMarcaTexto.isEmpty()) {
            vista.mostrarMensaje("Completa todos los campos.");
            return;
        }

        try {
            int idMarca = Integer.parseInt(idMarcaTexto);

            if (idMarca <= 0) {
                vista.mostrarMensaje("El ID de marca debe ser positivo.");
                return;
            }

            int idModelo = (int) vista.tabla.getValueAt(fila, 0);

            Modelo m = new Modelo(idModelo, nombre, idMarca);
            modelo.actualizar(m);

            vista.mostrarMensaje("Modelo modificado correctamente.");
            vista.limpiar();
            cargarModelos();

        } catch (NumberFormatException e) {
            vista.mostrarMensaje("El ID de marca debe ser un número entero.");
        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo modificar. Verifica que la marca exista.\n" + e.getMessage()
            );
        }
    }

    private void eliminar() {
        int fila = vista.tabla.getSelectedRow();

        if (fila == -1) {
            vista.mostrarMensaje("Selecciona un modelo de la tabla.");
            return;
        }

        if (!vista.confirmarEliminacion()) {
            return;
        }

        try {
            int idModelo = (int) vista.tabla.getValueAt(fila, 0);

            modelo.eliminar(idModelo);

            vista.mostrarMensaje("Modelo eliminado correctamente.");
            vista.limpiar();
            cargarModelos();

        } catch (SQLException e) {
            vista.mostrarMensaje(
                "No se pudo eliminar. Comprueba que ningún vehículo utilice este modelo.\n"
                + e.getMessage()
            );
        }
    }

    private void seleccionarModelo() {
        int fila = vista.tabla.getSelectedRow();

        if (fila != -1) {
            vista.txtNombre.setText(
                vista.tabla.getValueAt(fila, 1).toString()
            );

            vista.txtIdMarca.setText(
                vista.tabla.getValueAt(fila, 2).toString()
            );
        }
    }
}

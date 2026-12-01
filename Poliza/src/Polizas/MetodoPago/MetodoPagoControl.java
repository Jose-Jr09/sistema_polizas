package Polizas.MetodoPago;

import java.sql.SQLException;

public class MetodoPagoControl {
    private final MetodoPagoVista vista;
    private final MetodoPagoModelo dao;

    public MetodoPagoControl(MetodoPagoVista vista) {
        this.vista = vista;
        this.dao = new MetodoPagoModelo();
        recargar();
        vista.btnActualizar.addActionListener(e -> recargar());
        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());
        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionar();
        });
    }

    private void recargar() {
        try {
            vista.modeloTabla.setRowCount(0);
            for (MetodoPago m : dao.listar()) {
                vista.modeloTabla.addRow(new Object[]{m.getIdMetodoPago(), m.getNombre()});
            }
        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudieron cargar los métodos: " + e.getMessage());
        }
    }

    private String nombreValido() {
        String nombre = vista.getNombre();
        if (nombre.isEmpty() || nombre.length() > 60) {
            throw new IllegalArgumentException("Introduce el nombre del método (1 a 60 caracteres).");
        }
        return nombre;
    }

    private int idSeleccionado() {
        int fila = vista.tabla.getSelectedRow();
        if (fila < 0) throw new IllegalArgumentException("Selecciona un método de pago de la tabla.");
        return ((Number) vista.modeloTabla.getValueAt(vista.tabla.convertRowIndexToModel(fila), 0)).intValue();
    }

    private void guardar() {
        try {
            String nombre = nombreValido();
            if (dao.existeNombre(nombre, 0)) {
                recargar();
                vista.mostrarMensaje("El método '" + nombre + "' ya existe. Puedes seleccionarlo en la tabla.");
                return;
            }
            dao.insertar(new MetodoPago(0, nombre));
            recargar();
            vista.limpiar();
            vista.mostrarMensaje("Método registrado.");
        } catch (SQLException | IllegalArgumentException e) {
            vista.mostrarMensaje("No se pudo registrar: " + e.getMessage());
        }
    }

    private void modificar() {
        try {
            int id = idSeleccionado();
            String nombre = nombreValido();
            if (dao.existeNombre(nombre, id)) {
                vista.mostrarMensaje("Ya existe otro método con ese nombre.");
                return;
            }
            dao.actualizar(new MetodoPago(id, nombre));
            recargar();
            vista.limpiar();
            vista.mostrarMensaje("Método actualizado.");
        } catch (SQLException | IllegalArgumentException e) {
            vista.mostrarMensaje("No se pudo modificar: " + e.getMessage());
        }
    }

    private void eliminar() {
        try {
            int id = idSeleccionado();
            if (!vista.confirmarEliminacion()) return;
            dao.eliminar(id);
            recargar();
            vista.limpiar();
            vista.mostrarMensaje("Método eliminado.");
        } catch (SQLException e) {
            vista.mostrarMensaje("No se puede eliminar si ya está asociado a pagos. " + e.getMessage());
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje(e.getMessage());
        }
    }

    private void seleccionar() {
        int fila = vista.tabla.getSelectedRow();
        if (fila < 0) return;
        int filaModelo = vista.tabla.convertRowIndexToModel(fila);
        vista.txtNombre.setText(String.valueOf(vista.modeloTabla.getValueAt(filaModelo, 1)));
    }
}
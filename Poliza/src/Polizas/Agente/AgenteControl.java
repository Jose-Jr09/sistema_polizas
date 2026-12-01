package Polizas.Agente;

import Polizas.General.OpcionCatalogo;
import java.sql.SQLException;
import java.util.List;

public class AgenteControl {
    private final AgenteVista vista;
    private final AgenteModelo dao;

    public AgenteControl(AgenteVista vista) {
        this.vista = vista;
        this.dao = new AgenteModelo();
        recargar();
        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());
        vista.btnActualizar.addActionListener(e -> recargar());
        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionar();
        });
    }

    private void recargar() {
        try {
            int anterior = vista.getIdDespacho();
            List<OpcionCatalogo> despachos = dao.listarDespachos();
            vista.cmbDespacho.removeAllItems();
            for (OpcionCatalogo d : despachos) vista.cmbDespacho.addItem(d);
            if (anterior > 0) vista.seleccionarDespacho(anterior);
            if (vista.getIdDespacho() == 0 && vista.cmbDespacho.getItemCount() > 0) vista.cmbDespacho.setSelectedIndex(0);
            cargarAgentes();
        } catch (SQLException e) {
            vista.mostrarMensaje("No fue posible cargar agentes o despachos: " + e.getMessage());
        }
    }

    private void cargarAgentes() throws SQLException {
        vista.modeloTabla.setRowCount(0);
        for (Agente a : dao.listar()) {
            vista.modeloTabla.addRow(new Object[]{
                a.getIdAgente(), a.getNombre(), a.getTelefono(), a.getEmail(), a.getIdDespacho(), a.getNombreDespacho()
            });
        }
    }

    private Agente datos() {
        if (vista.getNombre().isEmpty() || vista.getNombre().length() > 100) {
            throw new IllegalArgumentException("El nombre del agente es obligatorio (máximo 100 caracteres).");
        }
        if (vista.getIdDespacho() <= 0) {
            throw new IllegalArgumentException("Selecciona un despacho existente. Si lo creaste hace poco, pulsa Recargar catálogos.");
        }
        if (vista.getTelefono().length() > 20) throw new IllegalArgumentException("El teléfono no puede superar 20 caracteres.");
        if (!vista.getCorreo().isEmpty() &&
            (!vista.getCorreo().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$") || vista.getCorreo().length() > 150)) {
            throw new IllegalArgumentException("Escribe un correo válido (máximo 150 caracteres).");
        }
        Agente a = new Agente();
        a.setNombre(vista.getNombre());
        a.setTelefono(vista.getTelefono().isEmpty() ? null : vista.getTelefono());
        a.setEmail(vista.getCorreo().isEmpty() ? null : vista.getCorreo());
        a.setIdDespacho(vista.getIdDespacho());
        return a;
    }

    private void guardar() {
        try {
            dao.insertar(datos());
            cargarAgentes();
            vista.limpiar();
            vista.mostrarMensaje("Agente de ventas registrado correctamente.");
        } catch (IllegalArgumentException | SQLException e) {
            vista.mostrarMensaje("No se pudo guardar el agente: " + e.getMessage());
        }
    }

    private int seleccionado() {
        int fila = vista.tabla.getSelectedRow();
        if (fila < 0) throw new IllegalArgumentException("Selecciona un agente de la tabla.");
        return ((Number) vista.modeloTabla.getValueAt(vista.tabla.convertRowIndexToModel(fila), 0)).intValue();
    }

    private void modificar() {
        try {
            int id = seleccionado();
            Agente a = datos();
            a.setIdAgente(id);
            dao.actualizar(a);
            cargarAgentes();
            vista.limpiar();
            vista.mostrarMensaje("Agente actualizado.");
        } catch (IllegalArgumentException | SQLException e) {
            vista.mostrarMensaje("No se pudo modificar el agente: " + e.getMessage());
        }
    }

    private void eliminar() {
        try {
            int id = seleccionado();
            if (!vista.confirmarEliminacion()) return;
            dao.eliminar(id);
            cargarAgentes();
            vista.limpiar();
            vista.mostrarMensaje("Agente eliminado.");
        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo eliminar el agente. Si tiene pólizas o usuario, está protegido por FK. " + e.getMessage());
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje(e.getMessage());
        }
    }

    private void seleccionar() {
        int fila = vista.tabla.getSelectedRow();
        if (fila < 0) return;
        int f = vista.tabla.convertRowIndexToModel(fila);
        vista.txtNombre.setText(String.valueOf(vista.modeloTabla.getValueAt(f, 1)));
        Object telefono = vista.modeloTabla.getValueAt(f, 2);
        Object correo = vista.modeloTabla.getValueAt(f, 3);
        vista.txtTelefono.setText(telefono == null ? "" : telefono.toString());
        vista.txtCorreo.setText(correo == null ? "" : correo.toString());
        vista.seleccionarDespacho(((Number) vista.modeloTabla.getValueAt(f, 4)).intValue());
    }
}

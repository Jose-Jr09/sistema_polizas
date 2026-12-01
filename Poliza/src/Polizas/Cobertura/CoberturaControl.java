package Polizas.Cobertura;

import Polizas.General.OpcionCatalogo;
import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.List;
import javax.swing.table.DefaultTableModel;

public class CoberturaControl {
    private final CoberturaVista vista;
    private final CoberturaModelo dao;

    public CoberturaControl(CoberturaVista vista) {
        this.vista = vista;
        this.dao = new CoberturaModelo();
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
            int anterior = vista.getIdCompania();
            List<OpcionCatalogo> companias = dao.listarCompanias();
            vista.cmbCompania.removeAllItems();
            for (OpcionCatalogo c : companias) vista.cmbCompania.addItem(c);
            if (anterior > 0) vista.seleccionarCompania(anterior);
            if (vista.getIdCompania() == 0 && vista.cmbCompania.getItemCount() > 0) {
                vista.cmbCompania.setSelectedIndex(0);
            }
            cargarCoberturas();
        } catch (SQLException ex) {
            vista.mostrarMensaje("Error al consultar las aseguradoras/coberturas: " + ex.getMessage());
        }
    }

    private void cargarCoberturas() throws SQLException {
        DefaultTableModel m = vista.modeloTabla;
        m.setRowCount(0);
        for (Cobertura c : dao.listar()) {
            m.addRow(new Object[]{c.getIdCobertura(), c.getNombrePaquete(), c.getVersion(),
                c.getIdCompania(), c.getNombreCompania(), c.getPrimaBase(), c.isVigente(), c.getDescripcion()});
        }
    }

    private Cobertura obtenerFormulario() {
        if (vista.getIdCompania() <= 0) {
            throw new IllegalArgumentException("Selecciona una aseguradora existente. Si la acabas de crear, pulsa Recargar catálogos.");
        }
        if (vista.getNombre().isEmpty() || vista.getNombre().length() > 80) {
            throw new IllegalArgumentException("El nombre del paquete es obligatorio y debe tener hasta 80 caracteres.");
        }
        if (vista.getDescripcion().length() > 300) {
            throw new IllegalArgumentException("La descripción admite hasta 300 caracteres.");
        }
        BigDecimal prima;
        try { prima = new BigDecimal(vista.getPrimaBase()); }
        catch (NumberFormatException e) { throw new IllegalArgumentException("La prima base debe ser un número, por ejemplo 1500.00."); }
        if (prima.signum() < 0 || prima.scale() > 2 || prima.precision() - prima.scale() > 10) {
            throw new IllegalArgumentException("La prima debe ser >= 0, con máximo 10 enteros y 2 decimales.");
        }
        Cobertura c = new Cobertura();
        c.setIdCompania(vista.getIdCompania());
        c.setNombrePaquete(vista.getNombre());
        c.setVersion(vista.getVersion());
        c.setDescripcion(vista.getDescripcion().isEmpty() ? null : vista.getDescripcion());
        c.setPrimaBase(prima);
        c.setVigente(vista.isVigente());
        return c;
    }

    private void guardar() {
        try {
            dao.insertar(obtenerFormulario());
            cargarCoberturas();
            vista.limpiar();
            vista.mostrarMensaje("Paquete registrado correctamente.");
        } catch (IllegalArgumentException | SQLException e) {
            vista.mostrarMensaje("No se pudo registrar la cobertura: " + e.getMessage());
        }
    }

    private int idSeleccionado() {
        int filaVista = vista.tabla.getSelectedRow();
        if (filaVista < 0) throw new IllegalArgumentException("Selecciona un paquete en la tabla.");
        int filaModelo = vista.tabla.convertRowIndexToModel(filaVista);
        return ((Number) vista.modeloTabla.getValueAt(filaModelo, 0)).intValue();
    }

    private void modificar() {
        try {
            int id = idSeleccionado();
            Cobertura c = obtenerFormulario();
            c.setIdCobertura(id);
            dao.actualizar(c);
            cargarCoberturas();
            vista.limpiar();
            vista.mostrarMensaje("Paquete actualizado.");
        } catch (IllegalArgumentException | SQLException e) {
            vista.mostrarMensaje("No se pudo modificar: " + e.getMessage());
        }
    }

    private void eliminar() {
        try {
            int id = idSeleccionado();
            if (!vista.confirmarEliminacion()) return;
            dao.eliminar(id);
            cargarCoberturas();
            vista.limpiar();
            vista.mostrarMensaje("Paquete eliminado.");
        } catch (SQLException e) {
            vista.mostrarMensaje("No se puede eliminar si tiene pólizas o detalles asociados. " + e.getMessage());
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje(e.getMessage());
        }
    }

    private void seleccionar() {
        int filaVista = vista.tabla.getSelectedRow();
        if (filaVista < 0) return;
        int f = vista.tabla.convertRowIndexToModel(filaVista);
        DefaultTableModel m = vista.modeloTabla;
        vista.txtNombre.setText(String.valueOf(m.getValueAt(f, 1)));
        vista.spVersion.setValue(((Number) m.getValueAt(f, 2)).intValue());
        vista.seleccionarCompania(((Number) m.getValueAt(f, 3)).intValue());
        vista.txtPrimaBase.setText(String.valueOf(m.getValueAt(f, 5)));
        vista.chkVigente.setSelected(Boolean.TRUE.equals(m.getValueAt(f, 6)));
        Object descripcion = m.getValueAt(f, 7);
        vista.txtDescripcion.setText(descripcion == null ? "" : descripcion.toString());
    }
}

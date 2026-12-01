package Polizas.Poliza;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

/** Controlador: eventos de botones y coordinación entre vista/servicio. */
public class PolizaControl {
    private final PolizaVista vista;
    private final PolizaModelo dao = new PolizaModelo();
    private final PolizaServicio servicio = new PolizaServicio(dao);
    private List<Poliza> polizas = new ArrayList<>();
    private boolean cargandoCatalogos;

    public PolizaControl(PolizaVista vista) {
        this.vista = vista;
        vista.getComboDespacho().addActionListener(e -> {
            if (!cargandoCatalogos) {
                try { actualizarCoberturas(); }
                catch (SQLException | IllegalStateException ex) {
                    vista.mostrarError("No se pudieron actualizar las coberturas: " + ex.getMessage());
                }
            }
        });
        vista.getBtnGuardar().addActionListener(e -> guardar());
        vista.getBtnModificar().addActionListener(e -> modificar());
        vista.getBtnEliminar().addActionListener(e -> eliminar());
        vista.getBtnLimpiar().addActionListener(e -> vista.limpiarCampos());
        vista.getBtnActualizar().addActionListener(e -> cargar());
        vista.getTablaPolizas().getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionar();
        });
        vista.addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { cargar(); }
        });
        cargar();
    }

    private void cargar() {
        try {
            // Evita disparar consultas durante el repoblado del selector de despachos.
            cargandoCatalogos = true;
            try {
                vista.cargarOpciones(dao.clientes(), dao.vehiculos(), dao.despachos(),
                        java.util.Collections.emptyList(), dao.agentes(), dao.administradores());
            } finally {
                cargandoCatalogos = false;
            }
            actualizarCoberturas();
            cargarPolizas();
        } catch (SQLException | IllegalStateException ex) {
            vista.mostrarError("No se pudieron cargar catálogos y pólizas: " + ex.getMessage());
        }
    }

    private void actualizarCoberturas() throws SQLException {
        vista.cargarCoberturas(dao.coberturasPorDespacho(vista.getIdDespachoSeleccionado()));
    }

    private void cargarPolizas() throws SQLException {
        polizas = servicio.listar();
        vista.getModeloTabla().setRowCount(0);
        for (Poliza p : polizas) {
            vista.getModeloTabla().addRow(new Object[]{
                p.getIdPoliza(), p.getNumeroPoliza(), p.getIdCliente(), p.getIdVehiculo(),
                p.getIdCobertura(), p.getFechaInicio(), p.getFechaFin(), p.getEstadoVisible(), p.getPrima()
            });
        }
    }
    private Poliza seleccionado() {
        int fila = vista.getTablaPolizas().getSelectedRow();
        if (fila < 0) throw new IllegalArgumentException("Selecciona una póliza de la tabla.");
        int filaModelo = vista.getTablaPolizas().convertRowIndexToModel(fila);
        int id = ((Number) vista.getModeloTabla().getValueAt(filaModelo, 0)).intValue();
        for (Poliza p : polizas) if (p.getIdPoliza() == id) return p;
        throw new IllegalArgumentException("La póliza seleccionada ya no está disponible.");
    }
    private void seleccionar() {
        if (vista.getTablaPolizas().getSelectedRow() < 0) return;
        try { vista.llenarCampos(seleccionado()); }
        catch (IllegalArgumentException ex) { vista.mostrarError(ex.getMessage()); }
    }
    private void guardar() {
        try {
            servicio.registrar(vista.leerFormulario());
            vista.mostrarMensaje("Póliza registrada correctamente.");
            vista.limpiarCampos();
            cargar();
        } catch (SQLException | IllegalStateException | IllegalArgumentException ex) {
            vista.mostrarError(mensaje(ex));
        }
    }
    private void modificar() {
        try {
            Poliza anterior = seleccionado();
            Poliza nueva = vista.leerFormulario();
            nueva.setIdPoliza(anterior.getIdPoliza());
            servicio.actualizar(nueva);
            vista.mostrarMensaje("Póliza actualizada correctamente.");
            vista.limpiarCampos();
            cargar();
        } catch (SQLException | IllegalStateException | IllegalArgumentException ex) {
            vista.mostrarError(mensaje(ex));
        }
    }
    private void eliminar() {
        try {
            Poliza p = seleccionado();
            if (JOptionPane.showConfirmDialog(vista,
                    "¿Eliminar DEFINITIVAMENTE la póliza " + p.getNumeroPoliza() + "?"
                    + "\nSi ya tiene pagos, MariaDB impedirá eliminarla.",
                    "Confirmar eliminación", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE) != JOptionPane.YES_OPTION) return;
            servicio.eliminar(p.getIdPoliza());
            vista.mostrarMensaje("Póliza eliminada físicamente de MariaDB.");
            vista.limpiarCampos();
            cargar();
        } catch (SQLException | IllegalStateException | IllegalArgumentException ex) {
            vista.mostrarError(mensaje(ex));
        }
    }
    private String mensaje(Exception e) {
        if (e instanceof SQLException) {
            SQLException x = (SQLException) e;
            if (x.getErrorCode() == 1062) return "Ya existe una póliza con ese número.";
            if (x.getErrorCode() == 1452) return "Una de las referencias no existe en MariaDB; revisa los catálogos.";
            if (x.getErrorCode() == 1451) return "No se puede eliminar la póliza: tiene pagos asociados.";
            return "Error SQL: " + x.getMessage();
        }
        return e.getMessage();
    }
}


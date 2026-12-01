package Polizas.Administrador;

import Polizas.General.OpcionCatalogo;
import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;
import java.util.List;

/** Controla eventos Swing y realiza validaciones simples del formulario.
 *  El acceso a datos queda en AdministradorModelo (DAO).
 */
public class AdministradorControl {
    private final AdministradorVista vista;
    private final AdministradorModelo dao;

    public AdministradorControl(AdministradorVista vista) {
        this.vista = vista;
        this.dao = new AdministradorModelo();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());
        vista.btnRecargar.addActionListener(e -> recargar());
        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionarFila();
        });
        vista.addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { recargar(); }
        });
        recargar();
    }

    private void recargar() {
        try {
            int despachoAnterior = vista.getIdDespacho();
            List<OpcionCatalogo> despachos = dao.listarDespachos();
            vista.cmbDespacho.removeAllItems();
            for (OpcionCatalogo despacho : despachos) {
                vista.cmbDespacho.addItem(despacho);
            }
            if (despachoAnterior > 0) vista.seleccionarDespacho(despachoAnterior);
            if (vista.getIdDespacho() == 0 && vista.cmbDespacho.getItemCount() > 0) {
                vista.cmbDespacho.setSelectedIndex(0);
            }
            cargarAdministradores();
        } catch (SQLException | IllegalStateException ex) {
            vista.mensaje("No se pudieron cargar administradores o despachos: " + mensajeError(ex));
        }
    }

    private void cargarAdministradores() throws SQLException {
        vista.modeloTabla.setRowCount(0);
        for (Administrador a : dao.listar()) {
            vista.modeloTabla.addRow(new Object[]{
                a.getIdAdmin(), a.getNombre(), a.getTelefono(), a.getEmail(),
                a.getIdDespacho(), a.getNombreDespacho()
            });
        }
    }

    private Administrador datosFormulario() {
        String nombre = vista.getNombre();
        String telefono = vista.getTelefono();
        String email = vista.getEmail();
        int idDespacho = vista.getIdDespacho();

        if (nombre.isEmpty() || nombre.length() > 100) {
            throw new IllegalArgumentException("El nombre es obligatorio (máximo 100 caracteres).");
        }
        if (idDespacho <= 0) {
            throw new IllegalArgumentException("Selecciona un despacho existente.");
        }
        if (telefono.length() > 20) {
            throw new IllegalArgumentException("El teléfono admite máximo 20 caracteres.");
        }
        if (!email.isEmpty() && (email.length() > 150 ||
                !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$"))) {
            throw new IllegalArgumentException("Correo electrónico inválido (máximo 150 caracteres).");
        }

        Administrador admin = new Administrador();
        admin.setNombre(nombre);
        admin.setTelefono(telefono.isEmpty() ? null : telefono);
        admin.setEmail(email.isEmpty() ? null : email);
        admin.setIdDespacho(idDespacho);
        return admin;
    }

    private int idSeleccionado() {
        int fila = vista.tabla.getSelectedRow();
        if (fila < 0) throw new IllegalArgumentException("Selecciona un administrador de la tabla.");
        int filaModelo = vista.tabla.convertRowIndexToModel(fila);
        return ((Number) vista.modeloTabla.getValueAt(filaModelo, 0)).intValue();
    }

    private void guardar() {
        try {
            dao.insertar(datosFormulario());
            cargarAdministradores();
            vista.limpiar();
            vista.mensaje("Administrador registrado correctamente.");
        } catch (SQLException | IllegalArgumentException | IllegalStateException ex) {
            vista.mensaje("No se pudo guardar: " + mensajeError(ex));
        }
    }

    private void modificar() {
        try {
            int id = idSeleccionado();
            Administrador administrador = datosFormulario();
            administrador.setIdAdmin(id);
            dao.actualizar(administrador);
            cargarAdministradores();
            vista.limpiar();
            vista.mensaje("Administrador actualizado correctamente.");
        } catch (SQLException | IllegalArgumentException | IllegalStateException ex) {
            vista.mensaje("No se pudo modificar: " + mensajeError(ex));
        }
    }

    private void eliminar() {
        try {
            int id = idSeleccionado();
            if (!vista.confirmarEliminacion()) return;
            dao.eliminar(id);
            cargarAdministradores();
            vista.limpiar();
            vista.mensaje("Administrador eliminado definitivamente.");
        } catch (SQLException | IllegalArgumentException | IllegalStateException ex) {
            vista.mensaje("No se pudo eliminar: " + mensajeError(ex));
        }
    }

    private static String mensajeError(Exception ex) {
        if (ex instanceof SQLException) {
            int codigo = ((SQLException) ex).getErrorCode();
            if (codigo == 1451) return "El administrador tiene pólizas o usuarios relacionados; no puede eliminarse.";
            if (codigo == 1452) return "El despacho seleccionado no existe. Recarga los catálogos.";
        }
        return ex.getMessage();
    }

    private void seleccionarFila() {
        int fila = vista.tabla.getSelectedRow();
        if (fila < 0) return;
        int f = vista.tabla.convertRowIndexToModel(fila);
        vista.txtNombre.setText(String.valueOf(vista.modeloTabla.getValueAt(f, 1)));
        Object telefono = vista.modeloTabla.getValueAt(f, 2);
        Object correo = vista.modeloTabla.getValueAt(f, 3);
        vista.txtTelefono.setText(telefono == null ? "" : telefono.toString());
        vista.txtEmail.setText(correo == null ? "" : correo.toString());
        vista.seleccionarDespacho(((Number) vista.modeloTabla.getValueAt(f, 4)).intValue());
    }
}

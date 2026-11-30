package Polizas.Modelo;

import java.awt.event.ComponentAdapter;
import java.awt.event.ComponentEvent;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Controla los eventos, comprueba los datos y coordina el DAO. */
public class ModeloControl {
    private final ModeloVista vista;
    private final ModeloModelo dao;
    private final Map<Integer, Modelo> modelosPorId = new HashMap<>();
    private final Map<Integer, String> nombresMarcas = new LinkedHashMap<>();

    public ModeloControl(ModeloVista vista) {
        this.vista = vista;
        this.dao = new ModeloModelo();

        vista.btnGuardar.addActionListener(e -> guardar());
        vista.btnModificar.addActionListener(e -> modificar());
        vista.btnEliminar.addActionListener(e -> eliminar());
        vista.btnLimpiar.addActionListener(e -> vista.limpiar());
        vista.tabla.getSelectionModel().addListSelectionListener(e -> {
            if (!e.getValueIsAdjusting()) seleccionarModelo();
        });
        // CardLayout crea la vista de antemano: al abrirla, refrescar las marcas
        // añadidas desde el módulo Marca durante esta misma ejecución.
        vista.addComponentListener(new ComponentAdapter() {
            @Override public void componentShown(ComponentEvent e) { recargar(); }
        });
        recargar();
    }

    private void recargar() {
        try {
            nombresMarcas.clear();
            nombresMarcas.putAll(dao.listarMarcas());
            vista.cargarMarcas(nombresMarcas);
            cargarModelos();
        } catch (SQLException e) {
            vista.mostrarMensaje("Error al cargar el catálogo: " + e.getMessage());
        }
    }

    private void cargarModelos() throws SQLException {
        List<Modelo> registros = dao.listar();
        modelosPorId.clear();
        vista.modeloTabla.setRowCount(0);
        for (Modelo m : registros) {
            modelosPorId.put(m.getIdModelo(), m);
            vista.modeloTabla.addRow(new Object[]{
                m.getIdModelo(), m.getNombre(), m.getAnioModelo(),
                m.getIdMarca(), nombresMarcas.getOrDefault(m.getIdMarca(), "(desconocida)")
            });
        }
    }

    private Modelo leerFormulario() {
        String nombre = vista.getNombre();
        if (nombre.isEmpty()) throw new IllegalArgumentException("Escribe el nombre del modelo.");
        if (nombre.length() > 100) throw new IllegalArgumentException("El nombre no debe exceder 100 caracteres.");
        int anio = vista.getAnioModelo();
        if (anio < 1900 || anio > 2155) throw new IllegalArgumentException("El año debe estar entre 1900 y 2155.");
        int marca = vista.getIdMarcaSeleccionada();
        if (marca <= 0) throw new IllegalArgumentException("Primero registra una marca en el catálogo MARCA.");
        return new Modelo(0, nombre, anio, marca);
    }

    private void guardar() {
        try {
            dao.insertar(leerFormulario());
            vista.mostrarMensaje("Modelo registrado correctamente.");
            vista.limpiar();
            recargar();
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje(e.getMessage());
        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo guardar: " + interpretarError(e));
        }
    }

    private void modificar() {
        Integer id = idSeleccionado();
        if (id == null) { vista.mostrarMensaje("Selecciona un modelo de la tabla."); return; }
        try {
            Modelo m = leerFormulario();
            m.setIdModelo(id);
            if (dao.actualizar(m) == 0) throw new SQLException("El modelo ya no existe.");
            vista.mostrarMensaje("Modelo modificado correctamente.");
            vista.limpiar();
            recargar();
        } catch (IllegalArgumentException e) {
            vista.mostrarMensaje(e.getMessage());
        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo modificar: " + interpretarError(e));
        }
    }

    private void eliminar() {
        Integer id = idSeleccionado();
        if (id == null) { vista.mostrarMensaje("Selecciona un modelo de la tabla."); return; }
        if (!vista.confirmarEliminacion()) return;
        try {
            if (dao.eliminar(id) == 0) throw new SQLException("El modelo ya no existe.");
            vista.mostrarMensaje("Modelo eliminado correctamente.");
            vista.limpiar();
            recargar();
        } catch (SQLException e) {
            vista.mostrarMensaje("No se pudo eliminar: " + interpretarError(e));
        }
    }

    private Integer idSeleccionado() {
        int fila = vista.tabla.getSelectedRow();
        if (fila < 0) return null;
        int filaModelo = vista.tabla.convertRowIndexToModel(fila);
        return ((Number) vista.modeloTabla.getValueAt(filaModelo, 0)).intValue();
    }

    private void seleccionarModelo() {
        Integer id = idSeleccionado();
        if (id != null) {
            Modelo m = modelosPorId.get(id);
            if (m != null) vista.seleccionarDatos(m);
        }
    }

    private String interpretarError(SQLException e) {
        if (e.getErrorCode() == 1062) return "Ya existe esa combinación de marca, modelo y año.";
        if (e.getErrorCode() == 1451) return "Este modelo ya está asociado a vehículos; no puede eliminarse.";
        if (e.getErrorCode() == 1452) return "La marca seleccionada no existe en la base de datos.";
        return e.getMessage();
    }
}

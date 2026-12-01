package Polizas.Poliza;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JSplitPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Vista Swing: solo presenta datos y recoge valores, no consulta MariaDB. */
public class PolizaVista extends JPanel {
    private final JTextField txtNumero = new JTextField(17);
    private final JTextField txtEmision = new JTextField(10);
    private final JTextField txtInicio = new JTextField(10);
    private final JTextField txtFin = new JTextField(10);
    private final JTextField txtPrima = new JTextField(10);
    private final JComboBox<String> cmbEstatus = new JComboBox<>(new String[]{"PENDIENTE", "ACTIVA"});
    private final JComboBox<PolizaModelo.Opcion> cmbCliente = new JComboBox<>();
    private final JComboBox<PolizaModelo.Opcion> cmbVehiculo = new JComboBox<>();
    private final JComboBox<PolizaModelo.Opcion> cmbDespacho = new JComboBox<>();
    private final JComboBox<PolizaModelo.Opcion> cmbCobertura = new JComboBox<>();
    private final JComboBox<PolizaModelo.Opcion> cmbAgente = new JComboBox<>();
    private final JComboBox<PolizaModelo.Opcion> cmbAdmin = new JComboBox<>();

    private final JButton btnGuardar = new JButton("Guardar");
    private final JButton btnModificar = new JButton("Modificar");
    private final JButton btnEliminar = new JButton("Eliminar póliza");
    private final JButton btnLimpiar = new JButton("Limpiar");
    private final JButton btnActualizar = new JButton("Actualizar listas");
    private final DefaultTableModel tablaDatos = new DefaultTableModel(
            new Object[]{"ID", "Número", "Cliente", "Vehículo", "Cobertura", "Inicio", "Fin", "Estatus", "Prima"}, 0) {
        @Override public boolean isCellEditable(int r, int c) { return false; }
    };
    private final JTable tabla = new JTable(tablaDatos);

    public PolizaVista() {
        super(new BorderLayout(8, 8));
        setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        JLabel titulo = new JLabel("GESTIÓN DE PÓLIZAS", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Datos contractuales  ·  fechas AAAA-MM-DD"));
        agregar(formulario, 0, 0, "Número de póliza *", txtNumero);
        agregar(formulario, 1, 0, "Fecha de emisión *", txtEmision);
        agregar(formulario, 2, 0, "Inicio *", txtInicio);
        agregar(formulario, 3, 0, "Fin *", txtFin);
        agregar(formulario, 4, 0, "Prima *", txtPrima);
        agregar(formulario, 5, 0, "Estatus *", cmbEstatus);
        agregar(formulario, 0, 1, "Cliente *", cmbCliente);
        agregar(formulario, 1, 1, "Vehículo *", cmbVehiculo);
        agregar(formulario, 2, 1, "Despacho *", cmbDespacho);
        agregar(formulario, 3, 1, "Paquete de cobertura *", cmbCobertura);
        agregar(formulario, 4, 1, "Agente *", cmbAgente);
        agregar(formulario, 5, 1, "Administrador *", cmbAdmin);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 7, 7));
        botones.add(btnGuardar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);
        botones.add(btnActualizar);

        JPanel superior = new JPanel(new BorderLayout());
        superior.add(new JScrollPane(formulario), BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);

        tabla.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tabla.setAutoCreateRowSorter(true);
        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setBorder(BorderFactory.createTitledBorder("Pólizas registradas (selecciona una para modificar o eliminar)"));
        JSplitPane divisor = new JSplitPane(JSplitPane.VERTICAL_SPLIT, superior, scroll);
        divisor.setResizeWeight(0.55);
        divisor.setDividerLocation(360);
        add(divisor, BorderLayout.CENTER);
        limpiarCampos();
    }

    private void agregar(JPanel panel, int fila, int columna, String etiqueta, java.awt.Component componente) {
        GridBagConstraints a = new GridBagConstraints();
        a.gridx = columna * 2;
        a.gridy = fila;
        a.anchor = GridBagConstraints.LINE_END;
        a.insets = new Insets(5, 7, 5, 4);
        panel.add(new JLabel(etiqueta + ":"), a);
        GridBagConstraints b = new GridBagConstraints();
        b.gridx = columna * 2 + 1;
        b.gridy = fila;
        b.weightx = 1.0;
        b.fill = GridBagConstraints.HORIZONTAL;
        b.insets = new Insets(5, 2, 5, 12);
        panel.add(componente, b);
    }

    public void cargarOpciones(List<PolizaModelo.Opcion> clientes,
            List<PolizaModelo.Opcion> vehiculos,
            List<PolizaModelo.Opcion> despachos,
            List<PolizaModelo.Opcion> coberturas,
            List<PolizaModelo.Opcion> agentes,
            List<PolizaModelo.Opcion> administradores) {
        poblar(cmbCliente, clientes);
        poblar(cmbVehiculo, vehiculos);
        poblar(cmbDespacho, despachos);
        poblar(cmbCobertura, coberturas);
        poblar(cmbAgente, agentes);
        poblar(cmbAdmin, administradores);
    }

    /** Actualiza únicamente la lista de coberturas sin alterar el resto del formulario. */
    public void cargarCoberturas(List<PolizaModelo.Opcion> datos) {
        int idAnterior = obtenerId(cmbCobertura);
        poblar(cmbCobertura, datos);
        for (int i = 0; i < cmbCobertura.getItemCount(); i++) {
            if (cmbCobertura.getItemAt(i).getId() == idAnterior) {
                cmbCobertura.setSelectedIndex(i);
                break;
            }
        }
    }

    public JComboBox<PolizaModelo.Opcion> getComboDespacho() { return cmbDespacho; }
    public int getIdDespachoSeleccionado() { return obtenerId(cmbDespacho); }

    private void poblar(JComboBox<PolizaModelo.Opcion> combo, List<PolizaModelo.Opcion> datos) {
        combo.removeAllItems();
        for (PolizaModelo.Opcion x : datos) combo.addItem(x);
    }

    private static int obtenerId(JComboBox<PolizaModelo.Opcion> combo) {
        PolizaModelo.Opcion seleccionado = (PolizaModelo.Opcion) combo.getSelectedItem();
        return seleccionado == null ? 0 : seleccionado.getId();
    }
    private static void seleccionarId(JComboBox<PolizaModelo.Opcion> combo, int id) {
        for (int i = 0; i < combo.getItemCount(); i++) {
            if (combo.getItemAt(i).getId() == id) {
                combo.setSelectedIndex(i);
                return;
            }
        }
        combo.addItem(new PolizaModelo.Opcion(id, "Registro #" + id + " (no disponible en catálogo activo)"));
        combo.setSelectedIndex(combo.getItemCount() - 1);
    }

    public Poliza leerFormulario() {
        Poliza p = new Poliza();
        p.setNumeroPoliza(txtNumero.getText().trim());
        try {
            p.setFechaEmision(LocalDate.parse(txtEmision.getText().trim()));
            p.setFechaInicio(LocalDate.parse(txtInicio.getText().trim()));
            p.setFechaFin(LocalDate.parse(txtFin.getText().trim()));
        } catch (java.time.format.DateTimeParseException ex) {
            throw new IllegalArgumentException("Escribe las fechas en formato AAAA-MM-DD, por ejemplo 2026-11-29.");
        }
        try {
            p.setPrima(new BigDecimal(txtPrima.getText().trim()));
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException("La prima debe ser numérica. Ejemplo: 2500.00");
        }
        p.setEstatus((String) cmbEstatus.getSelectedItem());
        p.setIdCliente(obtenerId(cmbCliente));
        p.setIdVehiculo(obtenerId(cmbVehiculo));
        p.setIdDespacho(obtenerId(cmbDespacho));
        p.setIdCobertura(obtenerId(cmbCobertura));
        p.setIdAgente(obtenerId(cmbAgente));
        p.setIdAdmin(obtenerId(cmbAdmin));
        return p;
    }

    public void llenarCampos(Poliza p) {
        txtNumero.setText(p.getNumeroPoliza());
        txtEmision.setText(p.getFechaEmision().toString());
        txtInicio.setText(p.getFechaInicio().toString());
        txtFin.setText(p.getFechaFin().toString());
        txtPrima.setText(p.getPrima().toPlainString());
        cmbEstatus.setSelectedItem("CANCELADA".equals(p.getEstatus()) ? "PENDIENTE" : p.getEstatus());
        seleccionarId(cmbCliente, p.getIdCliente());
        seleccionarId(cmbVehiculo, p.getIdVehiculo());
        seleccionarId(cmbDespacho, p.getIdDespacho());
        seleccionarId(cmbCobertura, p.getIdCobertura());
        seleccionarId(cmbAgente, p.getIdAgente());
        seleccionarId(cmbAdmin, p.getIdAdmin());
    }

    public void limpiarCampos() {
        txtNumero.setText("");
        txtEmision.setText(LocalDate.now().toString());
        txtInicio.setText(LocalDate.now().toString());
        txtFin.setText(LocalDate.now().plusYears(1).toString());
        txtPrima.setText("");
        cmbEstatus.setSelectedItem("PENDIENTE");
        tabla.clearSelection();
    }
    public DefaultTableModel getModeloTabla() { return tablaDatos; }
    public JTable getTablaPolizas() { return tabla; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnModificar() { return btnModificar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public JButton getBtnActualizar() { return btnActualizar; }
    public void mostrarMensaje(String mensaje) { JOptionPane.showMessageDialog(this, mensaje); }
    public void mostrarError(String mensaje) { JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE); }
}

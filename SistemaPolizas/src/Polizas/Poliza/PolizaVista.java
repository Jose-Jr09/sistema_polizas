
package Polizas.Poliza;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class PolizaVista extends JPanel {

    private JTextField txtNumero;
    private JTextField txtFechaEmision;
    private JTextField txtFechaInicio;
    private JTextField txtFechaFin;
    private JComboBox<String> cmbEstado;
    private JTextField txtPrima;
    private JTextField txtIdCliente;
    private JTextField txtIdVehiculo;
    private JTextField txtIdAseguradora;
    private JTextField txtIdAgente;

    private JButton btnGuardar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    private JTable tablaPolizas;
    private DefaultTableModel modeloTabla;

    public PolizaVista() {

        setLayout(new BorderLayout(10, 10));

        // TÍTULO
        JLabel titulo = new JLabel("GESTIÓN DE PÓLIZAS");

        titulo.setHorizontalAlignment(JLabel.CENTER);

        titulo.setFont(new java.awt.Font(
                "Arial", java.awt.Font.BOLD, 22
        ));

        add(titulo, BorderLayout.NORTH);

        // FORMULARIO
        JPanel formulario = new JPanel(new GridLayout(10, 2, 10, 8));

        formulario.setBorder(
                BorderFactory.createTitledBorder("Datos de la póliza")
        );

        txtNumero = new JTextField();
        txtFechaEmision = new JTextField();
        txtFechaInicio = new JTextField();
        txtFechaFin = new JTextField();

        cmbEstado = new JComboBox<>(new String[]{
            "PENDIENTE",
            "ACTIVA",
            "VENCIDA",
            "CANCELADA"
        });

        txtPrima = new JTextField();
        txtIdCliente = new JTextField();
        txtIdVehiculo = new JTextField();
        txtIdAseguradora = new JTextField();
        txtIdAgente = new JTextField();

        formulario.add(new JLabel("Número de póliza:"));
        formulario.add(txtNumero);

        formulario.add(new JLabel("Fecha de emisión (AAAA-MM-DD):"));
        formulario.add(txtFechaEmision);

        formulario.add(new JLabel("Fecha de inicio (AAAA-MM-DD):"));
        formulario.add(txtFechaInicio);

        formulario.add(new JLabel("Fecha de fin (AAAA-MM-DD):"));
        formulario.add(txtFechaFin);

        formulario.add(new JLabel("Estado:"));
        formulario.add(cmbEstado);

        formulario.add(new JLabel("Prima total:"));
        formulario.add(txtPrima);

        formulario.add(new JLabel("ID del cliente:"));
        formulario.add(txtIdCliente);

        formulario.add(new JLabel("ID del vehículo:"));
        formulario.add(txtIdVehiculo);

        formulario.add(new JLabel("ID de la aseguradora:"));
        formulario.add(txtIdAseguradora);

        formulario.add(new JLabel("ID del agente:"));
        formulario.add(txtIdAgente);

        // BOTONES
        btnGuardar = new JButton("Guardar");
        btnModificar = new JButton("Modificar");
        btnEliminar = new JButton("Eliminar");
        btnLimpiar = new JButton("Limpiar");

        JPanel botones = new JPanel(new GridLayout(1, 4, 10, 10));

        botones.add(btnGuardar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel panelSuperior = new JPanel(new BorderLayout(10, 10));

        panelSuperior.add(formulario, BorderLayout.CENTER);
        panelSuperior.add(botones, BorderLayout.SOUTH);

        add(panelSuperior, BorderLayout.CENTER);

        // TABLA
        modeloTabla = new DefaultTableModel(
                new Object[]{
                    "ID", "Número", "Emisión", "Inicio", "Fin",
                    "Estado", "Prima", "ID Cliente", "ID Vehículo",
                    "ID Aseguradora", "ID Agente"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaPolizas = new JTable(modeloTabla);

        tablaPolizas.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTabla = new JScrollPane(tablaPolizas);

        scrollTabla.setBorder(
                BorderFactory.createTitledBorder("Pólizas registradas")
        );

        add(scrollTabla, BorderLayout.SOUTH);

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    // OBTENER DATOS

    public String getNumero() {
        return txtNumero.getText().trim();
    }

    public String getFechaEmision() {
        return txtFechaEmision.getText().trim();
    }

    public String getFechaInicio() {
        return txtFechaInicio.getText().trim();
    }

    public String getFechaFin() {
        return txtFechaFin.getText().trim();
    }

    public String getEstado() {
        return cmbEstado.getSelectedItem().toString();
    }

    public String getPrima() {
        return txtPrima.getText().trim();
    }

    public String getIdCliente() {
        return txtIdCliente.getText().trim();
    }

    public String getIdVehiculo() {
        return txtIdVehiculo.getText().trim();
    }

    public String getIdAseguradora() {
        return txtIdAseguradora.getText().trim();
    }

    public String getIdAgente() {
        return txtIdAgente.getText().trim();
    }

    // LIMPIAR FORMULARIO

    public void limpiarCampos() {

        txtNumero.setText("");
        txtFechaEmision.setText("");
        txtFechaInicio.setText("");
        txtFechaFin.setText("");
        cmbEstado.setSelectedIndex(0);
        txtPrima.setText("");
        txtIdCliente.setText("");
        txtIdVehiculo.setText("");
        txtIdAseguradora.setText("");
        txtIdAgente.setText("");

        tablaPolizas.clearSelection();
    }

    // LLENAR FORMULARIO

    public void llenarCampos(Poliza poliza) {

        txtNumero.setText(poliza.getNumeroPoliza());
        txtFechaEmision.setText(
                poliza.getFechaEmision().toString()
        );
        txtFechaInicio.setText(
                poliza.getFechaInicio().toString()
        );
        txtFechaFin.setText(
                poliza.getFechaFin().toString()
        );

        cmbEstado.setSelectedItem(poliza.getEstado());

        txtPrima.setText(String.valueOf(poliza.getPrimaTotal()));
        txtIdCliente.setText(String.valueOf(poliza.getIdCliente()));
        txtIdVehiculo.setText(String.valueOf(poliza.getIdVehiculo()));
        txtIdAseguradora.setText(
                String.valueOf(poliza.getIdAseguradora())
        );
        txtIdAgente.setText(String.valueOf(poliza.getIdAgente()));
    }

    // TABLA

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }

    public JTable getTablaPolizas() {
        return tablaPolizas;
    }

    // BOTONES

    public JButton getBtnGuardar() {
        return btnGuardar;
    }

    public JButton getBtnModificar() {
        return btnModificar;
    }

    public JButton getBtnEliminar() {
        return btnEliminar;
    }

    public JButton getBtnLimpiar() {
        return btnLimpiar;
    }

    // MENSAJES

    public void mostrarMensaje(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje);
    }

    public void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(
                this,
                mensaje,
                "Error",
                JOptionPane.ERROR_MESSAGE
        );
    }
}

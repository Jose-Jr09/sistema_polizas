
package Polizas.Vehiculo;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.*;
import javax.swing.table.DefaultTableModel;

public class VehiculoVista extends JPanel {

    private JTextField txtNumeroSerie;
    private JTextField txtPlacas;
    private JTextField txtAnio;
    private JTextField txtUso;
    private JTextField txtIdCliente;
    private JTextField txtIdModelo;
    private JTextField txtIdTipoVehiculo;

    private JButton btnGuardar;
    private JButton btnModificar;
    private JButton btnEliminar;
    private JButton btnLimpiar;

    private JTable tablaVehiculos;
    private DefaultTableModel modeloTabla;

    public VehiculoVista() {

        setLayout(new BorderLayout(10, 10));

        // TÍTULO
        JLabel titulo = new JLabel("GESTIÓN DE VEHÍCULOS");
        titulo.setHorizontalAlignment(JLabel.CENTER);
        titulo.setFont(new java.awt.Font(
                "Arial", java.awt.Font.BOLD, 22
        ));

        add(titulo, BorderLayout.NORTH);

        // FORMULARIO
        JPanel formulario = new JPanel(new GridLayout(7, 2, 10, 10));

        formulario.setBorder(
                BorderFactory.createTitledBorder("Datos del vehículo")
        );

        txtNumeroSerie = new JTextField();
        txtPlacas = new JTextField();
        txtAnio = new JTextField();
        txtUso = new JTextField();
        txtIdCliente = new JTextField();
        txtIdModelo = new JTextField();
        txtIdTipoVehiculo = new JTextField();

        formulario.add(new JLabel("Número de serie:"));
        formulario.add(txtNumeroSerie);

        formulario.add(new JLabel("Placas:"));
        formulario.add(txtPlacas);

        formulario.add(new JLabel("Año:"));
        formulario.add(txtAnio);

        formulario.add(new JLabel("Uso:"));
        formulario.add(txtUso);

        formulario.add(new JLabel("ID del cliente:"));
        formulario.add(txtIdCliente);

        formulario.add(new JLabel("ID del modelo:"));
        formulario.add(txtIdModelo);

        formulario.add(new JLabel("ID del tipo de vehículo:"));
        formulario.add(txtIdTipoVehiculo);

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
                    "ID", "Número de serie", "Placas", "Año",
                    "Uso", "ID Cliente", "ID Modelo", "ID Tipo"
                }, 0
        ) {
            @Override
            public boolean isCellEditable(int fila, int columna) {
                return false;
            }
        };

        tablaVehiculos = new JTable(modeloTabla);

        tablaVehiculos.setSelectionMode(
                ListSelectionModel.SINGLE_SELECTION
        );

        JScrollPane scrollTabla = new JScrollPane(tablaVehiculos);

        scrollTabla.setBorder(
                BorderFactory.createTitledBorder(
                        "Vehículos registrados"
                )
        );

        add(scrollTabla, BorderLayout.SOUTH);

        setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
    }

    // OBTENER DATOS DEL FORMULARIO

    public String getNumeroSerie() {
        return txtNumeroSerie.getText().trim();
    }

    public String getPlacas() {
        return txtPlacas.getText().trim();
    }

    public String getAnio() {
        return txtAnio.getText().trim();
    }

    public String getUso() {
        return txtUso.getText().trim();
    }

    public String getIdCliente() {
        return txtIdCliente.getText().trim();
    }

    public String getIdModelo() {
        return txtIdModelo.getText().trim();
    }

    public String getIdTipoVehiculo() {
        return txtIdTipoVehiculo.getText().trim();
    }

    // LIMPIAR FORMULARIO

    public void limpiarCampos() {

        txtNumeroSerie.setText("");
        txtPlacas.setText("");
        txtAnio.setText("");
        txtUso.setText("");
        txtIdCliente.setText("");
        txtIdModelo.setText("");
        txtIdTipoVehiculo.setText("");

        tablaVehiculos.clearSelection();
    }

    // CARGAR DATOS EN EL FORMULARIO

    public void llenarCampos(Vehiculo vehiculo) {

        txtNumeroSerie.setText(vehiculo.getNumeroSerie());
        txtPlacas.setText(vehiculo.getPlacas());
        txtAnio.setText(String.valueOf(vehiculo.getAnio()));
        txtUso.setText(vehiculo.getUso());
        txtIdCliente.setText(String.valueOf(vehiculo.getIdCliente()));
        txtIdModelo.setText(String.valueOf(vehiculo.getIdModelo()));
        txtIdTipoVehiculo.setText(
                String.valueOf(vehiculo.getIdTipoVehiculo())
        );
    }

    // TABLA

    public DefaultTableModel getModeloTabla() {
        return modeloTabla;
    }

    public JTable getTablaVehiculos() {
        return tablaVehiculos;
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

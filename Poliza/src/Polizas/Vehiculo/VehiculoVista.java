package Polizas.Vehiculo;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.ListSelectionModel;
import javax.swing.table.DefaultTableModel;

/** Vista Swing del módulo de vehículos. */
public class VehiculoVista extends JPanel {
    private final JTextField txtNumeroSerie = new JTextField(18);
    private final JTextField txtPlaca = new JTextField(12);
    private final JTextField txtMotor = new JTextField(18);
    private final JTextField txtUso = new JTextField(18);
    private final JTextField txtNumeroAsientos = new JTextField(8);
    private final JTextField txtIdModelo = new JTextField(8);
    private final JTextField txtIdTipo = new JTextField(8);

    private final JButton btnGuardar = new JButton("Guardar");
    private final JButton btnModificar = new JButton("Modificar");
    private final JButton btnEliminar = new JButton("Dar de baja");
    private final JButton btnLimpiar = new JButton("Limpiar");

    private final DefaultTableModel modeloTabla = new DefaultTableModel(
            new Object[]{"ID", "Número de serie", "Placa", "Motor", "Uso", "Asientos", "ID modelo", "ID tipo"}, 0) {
        @Override
        public boolean isCellEditable(int fila, int columna) { return false; }
    };
    private final JTable tablaVehiculos = new JTable(modeloTabla);

    public VehiculoVista() {
        setLayout(new BorderLayout(10, 10));
        setBorder(BorderFactory.createEmptyBorder(12, 12, 12, 12));
        JLabel titulo = new JLabel("GESTIÓN DE VEHÍCULOS", JLabel.CENTER);
        titulo.setFont(new Font("Arial", Font.BOLD, 22));
        add(titulo, BorderLayout.NORTH);

        JPanel formulario = new JPanel(new GridBagLayout());
        formulario.setBorder(BorderFactory.createTitledBorder("Datos del vehículo"));
        agregarCampo(formulario, 0, "Número de serie *:", txtNumeroSerie);
        agregarCampo(formulario, 1, "Placa (opcional):", txtPlaca);
        agregarCampo(formulario, 2, "Motor (opcional):", txtMotor);
        agregarCampo(formulario, 3, "Uso (opcional):", txtUso);
        agregarCampo(formulario, 4, "Número de asientos:", txtNumeroAsientos);
        agregarCampo(formulario, 5, "ID modelo *:", txtIdModelo);
        agregarCampo(formulario, 6, "ID tipo de vehículo *:", txtIdTipo);

        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 6));
        botones.add(btnGuardar);
        botones.add(btnModificar);
        botones.add(btnEliminar);
        botones.add(btnLimpiar);

        JPanel superior = new JPanel(new BorderLayout());
        superior.add(formulario, BorderLayout.CENTER);
        superior.add(botones, BorderLayout.SOUTH);
        add(superior, BorderLayout.WEST);

        tablaVehiculos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);
        tablaVehiculos.setAutoCreateRowSorter(true);
        JScrollPane scroll = new JScrollPane(tablaVehiculos);
        scroll.setBorder(BorderFactory.createTitledBorder("Vehículos activos"));
        add(scroll, BorderLayout.CENTER);
    }

    private void agregarCampo(JPanel panel, int fila, String etiqueta, JTextField campo) {
        GridBagConstraints a = new GridBagConstraints();
        a.gridx = 0; a.gridy = fila; a.anchor = GridBagConstraints.LINE_END;
        a.insets = new Insets(5, 5, 5, 5);
        panel.add(new JLabel(etiqueta), a);
        GridBagConstraints b = new GridBagConstraints();
        b.gridx = 1; b.gridy = fila; b.weightx = 1.0;
        b.fill = GridBagConstraints.HORIZONTAL;
        b.insets = new Insets(5, 5, 5, 5);
        panel.add(campo, b);
    }

    public String getNumeroSerie() { return txtNumeroSerie.getText().trim(); }
    public String getPlaca() { return txtPlaca.getText().trim(); }
    public String getMotor() { return txtMotor.getText().trim(); }
    public String getUso() { return txtUso.getText().trim(); }
    public String getNumeroAsientos() { return txtNumeroAsientos.getText().trim(); }
    public String getIdModelo() { return txtIdModelo.getText().trim(); }
    public String getIdTipo() { return txtIdTipo.getText().trim(); }

    public void limpiarCampos() {
        txtNumeroSerie.setText(""); txtPlaca.setText("");
        txtMotor.setText(""); txtUso.setText("");
        txtNumeroAsientos.setText(""); txtIdModelo.setText("");
        txtIdTipo.setText(""); tablaVehiculos.clearSelection();
    }

    public void llenarCampos(Vehiculo v) {
        txtNumeroSerie.setText(v.getNumeroSerie());
        txtPlaca.setText(v.getPlaca() == null ? "" : v.getPlaca());
        txtMotor.setText(v.getMotor() == null ? "" : v.getMotor());
        txtUso.setText(v.getUso() == null ? "" : v.getUso());
        txtNumeroAsientos.setText(v.getNumeroAsientos() == null ? "" : String.valueOf(v.getNumeroAsientos()));
        txtIdModelo.setText(String.valueOf(v.getIdModelo()));
        txtIdTipo.setText(String.valueOf(v.getIdTipo()));
    }

    public DefaultTableModel getModeloTabla() { return modeloTabla; }
    public JTable getTablaVehiculos() { return tablaVehiculos; }
    public JButton getBtnGuardar() { return btnGuardar; }
    public JButton getBtnModificar() { return btnModificar; }
    public JButton getBtnEliminar() { return btnEliminar; }
    public JButton getBtnLimpiar() { return btnLimpiar; }
    public void mostrarMensaje(String texto) { JOptionPane.showMessageDialog(this, texto); }
    public void mostrarError(String texto) {
        JOptionPane.showMessageDialog(this, texto, "Error", JOptionPane.ERROR_MESSAGE);
    }
}


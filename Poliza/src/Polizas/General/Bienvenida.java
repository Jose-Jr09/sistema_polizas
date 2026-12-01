

package Polizas.General;

import Polizas.Cliente.ClienteControl;
import Polizas.Cliente.ClienteVista;

import Polizas.Vehiculo.VehiculoControl;
import Polizas.Vehiculo.VehiculoVista;

import Polizas.Poliza.PolizaControl;
import Polizas.Poliza.PolizaVista;

import Polizas.Marca.MarcaControl;
import Polizas.Marca.MarcaVista;

import Polizas.Modelo.ModeloControl;
import Polizas.Modelo.ModeloVista;

import Polizas.TipoVehiculo.TipoVehiculoControl;
import Polizas.TipoVehiculo.TipoVehiculoVista;

import Polizas.Aseguradora.AseguradoraControl;
import Polizas.Aseguradora.AseguradoraVista;

import Polizas.Despacho.DespachoControl;
import Polizas.Despacho.DespachoVista;

import Polizas.Agente.AgenteControl;
import Polizas.Agente.AgenteVista;

import Polizas.Administrador.AdministradorControl;
import Polizas.Administrador.AdministradorVista;

import Polizas.Cobertura.CoberturaControl;
import Polizas.Cobertura.CoberturaVista;

import Polizas.MetodoPago.MetodoPagoControl;
import Polizas.MetodoPago.MetodoPagoVista;

import javax.swing.*;
import java.awt.*;

public class Bienvenida extends JFrame {

    private CardLayout contenido;
    private JPanel panelContenido;

    public Bienvenida() {

        setTitle("Sistema de Gestión de Pólizas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);

        contenido = new CardLayout();
        panelContenido = new JPanel(contenido);

        // Pantalla inicial
        JPanel inicio = new JPanel(new BorderLayout());

        JLabel titulo = new JLabel(
                "Sistema de Gestión de Pólizas",
                SwingConstants.CENTER
        );

        titulo.setFont(new Font("Arial", Font.BOLD, 28));

        inicio.add(titulo, BorderLayout.CENTER);

        panelContenido.add(inicio, "inicio");

        // Módulo de clientes
        ClienteVista vistaClientes = new ClienteVista();
        new ClienteControl(vistaClientes);
        panelContenido.add(vistaClientes, "clientes");

        // Módulo de vehículos
        VehiculoVista vistaVehiculos = new VehiculoVista();
        new VehiculoControl(vistaVehiculos);
        panelContenido.add(vistaVehiculos, "vehiculos");

        // Módulo de pólizas
        PolizaVista vistaPolizas = new PolizaVista();
        new PolizaControl(vistaPolizas);
        panelContenido.add(vistaPolizas, "polizas");

        // Catálogo de marcas
        MarcaVista vistaMarcas = new MarcaVista();
        new MarcaControl(vistaMarcas);
        panelContenido.add(vistaMarcas, "marcas");

        // Catálogo de modelos
        ModeloVista vistaModelos = new ModeloVista();
        new ModeloControl(vistaModelos);
        panelContenido.add(vistaModelos, "modelos");

        // Catálogo de tipos de vehículo
        TipoVehiculoVista vistaTipos = new TipoVehiculoVista();
        new TipoVehiculoControl(vistaTipos);
        panelContenido.add(vistaTipos, "tipos");

        // Catálogo de aseguradoras
        AseguradoraVista vistaAseguradoras = new AseguradoraVista();
        new AseguradoraControl(vistaAseguradoras);
        panelContenido.add(vistaAseguradoras, "aseguradoras");

        // Catálogo de despachos
        DespachoVista vistaDespachos = new DespachoVista();
        new DespachoControl(vistaDespachos);
        panelContenido.add(vistaDespachos, "despachos");

        // Catálogo de agentes
        AgenteVista vistaAgentes = new AgenteVista();
        new AgenteControl(vistaAgentes);
        panelContenido.add(vistaAgentes, "agentes");
        
         AdministradorVista vistaAdministrador = new AdministradorVista();
        new AdministradorControl(vistaAdministrador);
        panelContenido.add(vistaAdministrador, "Administrador");
        

        // Catálogo de coberturas
        CoberturaVista vistaCoberturas = new CoberturaVista();
        new CoberturaControl(vistaCoberturas);
        panelContenido.add(vistaCoberturas, "coberturas");

        // Catálogo de métodos de pago
        MetodoPagoVista vistaMetodos = new MetodoPagoVista();
        new MetodoPagoControl(vistaMetodos);
        panelContenido.add(vistaMetodos, "metodos");

        add(panelContenido, BorderLayout.CENTER);

        // Menú principal
        setJMenuBar(crearMenu());

        contenido.show(panelContenido, "inicio");
    }

    private JMenuBar crearMenu() {

        JMenuBar barra = new JMenuBar();

        // Menú Archivo
        JMenu menuArchivo = new JMenu("Archivo");

        JMenuItem itemInicio = new JMenuItem("Inicio");
        itemInicio.addActionListener(e -> mostrarPanel("inicio"));

        JMenuItem itemSalir = new JMenuItem("Salir");
        itemSalir.addActionListener(e -> System.exit(0));

        menuArchivo.add(itemInicio);
        menuArchivo.addSeparator();
        menuArchivo.add(itemSalir);

        // Menú Operaciones
        JMenu menuOperaciones = new JMenu("Operaciones");

        menuOperaciones.add(crearOpcion("Clientes", "clientes"));
        menuOperaciones.add(crearOpcion("Vehículos", "vehiculos"));
        menuOperaciones.add(crearOpcion("Pólizas", "polizas"));

        // Menú Catálogos
        JMenu menuCatalogos = new JMenu("Catálogos");

        menuCatalogos.add(crearOpcion("Marcas", "marcas"));
        menuCatalogos.add(crearOpcion("Modelos", "modelos"));
        menuCatalogos.add(crearOpcion("Tipos de vehículo", "tipos"));
        menuCatalogos.addSeparator();
        menuCatalogos.add(crearOpcion("Aseguradoras", "aseguradoras"));
        menuCatalogos.add(crearOpcion("Despachos", "despachos"));
        menuCatalogos.add(crearOpcion("Agentes de venta", "agentes"));
        menuCatalogos.addSeparator();
        menuCatalogos.add(crearOpcion("Administradores", "Administrador"));
        menuCatalogos.add(crearOpcion("Coberturas", "coberturas"));
        menuCatalogos.add(crearOpcion("Métodos de pago", "metodos"));

        barra.add(menuArchivo);
        barra.add(menuOperaciones);
        barra.add(menuCatalogos);

        return barra;
    }

    private JMenuItem crearOpcion(String nombre, String panel) {

        JMenuItem opcion = new JMenuItem(nombre);

        opcion.addActionListener(e -> mostrarPanel(panel));

        return opcion;
    }

    private void mostrarPanel(String nombre) {
        contenido.show(panelContenido, nombre);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Bienvenida().setVisible(true);
        });
    }
}

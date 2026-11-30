package Polizas.Cliente;

import java.sql.SQLException;
import java.util.ArrayList;

/** Reglas de negocio del módulo de clientes, separadas de Swing y SQL. */
public class ClienteServicio {
    private final ClienteModelo dao = new ClienteModelo();

    public ArrayList<Cliente> listar() throws SQLException {
        return dao.listar();
    }

    public void registrar(Cliente cliente) throws SQLException {
        validar(cliente);
        dao.insertar(cliente);
    }

    public boolean actualizar(Cliente cliente) throws SQLException {
        if (cliente.getIdCliente() <= 0) {
            throw new IllegalArgumentException("Debe seleccionar un cliente válido.");
        }
        validar(cliente);
        return dao.actualizar(cliente);
    }

    public boolean darDeBaja(int idCliente) throws SQLException {
        if (idCliente <= 0) {
            throw new IllegalArgumentException("Debe seleccionar un cliente válido.");
        }
        return dao.eliminar(idCliente);
    }

    private void validar(Cliente c) {
        if (c == null) throw new IllegalArgumentException("Cliente no válido.");
        c.setNombre(normalizar(c.getNombre()));
        c.setApellidoPaterno(normalizar(c.getApellidoPaterno()));
        c.setApellidoMaterno(normalizarOpcional(c.getApellidoMaterno()));
        c.setNumeroIne(normalizar(c.getNumeroIne()));
        c.setTelefono(normalizar(c.getTelefono()));
        c.setEmail(normalizarOpcional(c.getEmail()));

        requerido(c.getNombre(), "Nombre", 100);
        requerido(c.getApellidoPaterno(), "Apellido paterno", 100);
        requerido(c.getNumeroIne(), "Número de INE", 25);
        requerido(c.getTelefono(), "Teléfono", 20);
        if (c.getApellidoMaterno() != null && c.getApellidoMaterno().length() > 100) {
            throw new IllegalArgumentException("Apellido materno supera 100 caracteres.");
        }
        if (c.getEmail() != null) {
            if (c.getEmail().length() > 150 || !c.getEmail().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
                throw new IllegalArgumentException("El correo electrónico no es válido.");
            }
        }
    }

    private static String normalizar(String valor) {
        return valor == null ? "" : valor.trim();
    }

    private static String normalizarOpcional(String valor) {
        String resultado = normalizar(valor);
        return resultado.isEmpty() ? null : resultado;
    }

    private static void requerido(String valor, String campo, int maximo) {
        if (valor.isEmpty()) throw new IllegalArgumentException(campo + " es obligatorio.");
        if (valor.length() > maximo) throw new IllegalArgumentException(campo + " supera " + maximo + " caracteres.");
    }
}


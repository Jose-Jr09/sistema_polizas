package Polizas.Vehiculo;

import java.sql.SQLException;
import java.util.ArrayList;

/** Reglas de negocio y validación de datos del vehículo. */
public class VehiculoServicio {
    private final VehiculoModelo dao;

    public VehiculoServicio() {
        this(new VehiculoModelo());
    }

    public VehiculoServicio(VehiculoModelo dao) {
        if (dao == null) throw new IllegalArgumentException("El DAO es obligatorio.");
        this.dao = dao;
    }

    public ArrayList<Vehiculo> listar() throws SQLException {
        return dao.listar();
    }

    public void registrar(Vehiculo vehiculo) throws SQLException {
        validar(vehiculo);
        dao.insertar(vehiculo);
    }

    public void actualizar(Vehiculo vehiculo) throws SQLException {
        if (vehiculo == null || vehiculo.getIdVehiculo() <= 0) {
            throw new IllegalArgumentException("Selecciona un vehículo válido.");
        }
        validar(vehiculo);
        dao.actualizar(vehiculo);
    }

    public void darDeBaja(int idVehiculo) throws SQLException {
        if (idVehiculo <= 0) {
            throw new IllegalArgumentException("Identificador de vehículo inválido.");
        }
        dao.eliminar(idVehiculo);
    }

    public void validar(Vehiculo v) {
        if (v == null) throw new IllegalArgumentException("Faltan los datos del vehículo.");
        if (v.getIdModelo() <= 0 || v.getIdTipo() <= 0) {
            throw new IllegalArgumentException("ID modelo e ID tipo deben ser mayores que cero.");
        }
        v.setNumeroSerie(obligatorio(v.getNumeroSerie(), "Número de serie", 50));
        v.setPlaca(opcional(v.getPlaca(), "Placa", 20));
        v.setMotor(opcional(v.getMotor(), "Motor", 80));
        v.setUso(opcional(v.getUso(), "Uso", 60));
        if (v.getNumeroAsientos() != null &&
            (v.getNumeroAsientos() < 1 || v.getNumeroAsientos() > 65535)) {
            throw new IllegalArgumentException("Los asientos deben estar entre 1 y 65535.");
        }
    }

    private String obligatorio(String texto, String etiqueta, int max) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException(etiqueta + " es obligatorio.");
        }
        String normalizado = texto.trim();
        if (normalizado.length() > max) {
            throw new IllegalArgumentException(etiqueta + " no puede exceder " + max + " caracteres.");
        }
        return normalizado;
    }

    private String opcional(String texto, String etiqueta, int max) {
        if (texto == null || texto.trim().isEmpty()) return null;
        String normalizado = texto.trim();
        if (normalizado.length() > max) {
            throw new IllegalArgumentException(etiqueta + " no puede exceder " + max + " caracteres.");
        }
        return normalizado;
    }
}

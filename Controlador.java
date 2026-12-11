package controlador;

/**
 * @author IAN-B
 * @version ZX
 * Punto de paso entre frame y DAO
 * Atrapa errores y guía al usuario
 */

import conexion.Dao;
import modelo.Cliente;
import java.sql.SQLException;
import java.util.List;

public class Controlador {
    private final Dao dao;

    public Controlador() {
        this.dao = new Dao();
    }

    public void guardarCliente(Cliente c, boolean esNuevo) throws Exception {
        
        if (c.getNombre().trim().isEmpty() || c.getApellido().trim().isEmpty() || c.getDocumento().trim().isEmpty()) {
            throw new Exception("Los campos Nombre, Apellido y Documento son obligatorios.");
        }

        if (!c.getNombre().matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$") || !c.getApellido().matches("^[a-zA-ZáéíóúÁÉÍÓÚñÑ\\s]+$")) {
            throw new Exception("El Nombre y el Apellido solo pueden contener letras.");
        }

        if (!c.getDocumento().matches("^\\d{7,9}$")) {
            throw new Exception("El Documento debe contener solo números (entre 7 y 9 dígitos).");
        }
        
        if (!c.getCorreo().trim().isEmpty()) {
            String regexCorreo = "^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$";
            if (!c.getCorreo().matches(regexCorreo)) {
                throw new Exception("El formato del correo electrónico no es válido (ejemplo: usuario@dominio.com).");
            }
        }

        if (!c.getTelefono().trim().isEmpty() && !c.getTelefono().matches("^\\d+$")) {
            throw new Exception("El Teléfono solo puede contener números.");
        }

        int idExcluir = esNuevo ? -1 : c.getId();
        if (dao.existeDocumento(c.getDocumento(), idExcluir)) {
            throw new Exception("El documento ingresado ya está registrado en otro cliente activo.");
        }

        try {
            if (esNuevo) {
                dao.insertar(c);
            } else {
                dao.actualizar(c);
            }
        } catch (SQLException e) {
            throw new Exception("Error al guardar en la base de datos: " + e.getMessage());
        }
    }

    public List<Cliente> obtenerTodos() throws Exception {
        try {
            return dao.listarOrdenados();
        } catch (SQLException e) {
            throw new Exception("Error al cargar los clientes: " + e.getMessage());
        }
    }

    public List<Cliente> buscarClientes(String criterio) throws Exception {
        try {
            if (criterio == null || criterio.trim().isEmpty()) {
                return dao.listarOrdenados();
            }
            return dao.buscar(criterio);
        } catch (SQLException e) {
            throw new Exception("Error al buscar clientes: " + e.getMessage());
        }
    }

    public void eliminarCliente(int id) throws Exception {
        try {
            dao.eliminarLogico(id);
        } catch (SQLException e) {
            throw new Exception("Error al eliminar el cliente: " + e.getMessage());
        }
    }
}
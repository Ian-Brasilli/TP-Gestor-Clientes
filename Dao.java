package conexion;

/**
 * @author IAN-B
 * @version ZX
 * DAO, convierte los datos del programa a la base de datos
 */

import modelo.Cliente;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class Dao {

    public void insertar(Cliente c) throws SQLException {
        String sql = "INSERT INTO clientes (nombre, apellido, documento, telefono, correo, domicilio) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            pstmt.setString(1, c.getNombre());
            pstmt.setString(2, c.getApellido());
            pstmt.setString(3, c.getDocumento());
            pstmt.setString(4, c.getTelefono());
            pstmt.setString(5, c.getCorreo());
            pstmt.setString(6, c.getDomicilio());
            pstmt.executeUpdate();
            
            ResultSet rs = pstmt.getGeneratedKeys();
            if (rs.next()) c.setId(rs.getInt(1));
        }
    }

    public void actualizar(Cliente c) throws SQLException {
        String sql = "UPDATE clientes SET nombre=?, apellido=?, documento=?, telefono=?, correo=?, domicilio=? WHERE id=?";
        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, c.getNombre());
            pstmt.setString(2, c.getApellido());
            pstmt.setString(3, c.getDocumento());
            pstmt.setString(4, c.getTelefono());
            pstmt.setString(5, c.getCorreo());
            pstmt.setString(6, c.getDomicilio());
            pstmt.setInt(7, c.getId());
            pstmt.executeUpdate();
        }
    }

    public void eliminarLogico(int id) throws SQLException {
        String sql = "UPDATE clientes SET activo = FALSE WHERE id = ?";
        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);
            pstmt.executeUpdate();
        }
    }

    public List<Cliente> listarOrdenados() throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE activo = TRUE ORDER BY apellido ASC, nombre ASC";
        try (Connection conn = ConexionDB.getConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) lista.add(mapearCliente(rs));
        }
        return lista;
    }

    public List<Cliente> buscar(String criterio) throws SQLException {
        List<Cliente> lista = new ArrayList<>();
        String sql = "SELECT * FROM clientes WHERE activo = TRUE AND (documento LIKE ? OR apellido LIKE ? OR nombre LIKE ?) ORDER BY apellido ASC";
        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            String query = "%" + criterio + "%";
            pstmt.setString(1, query);
            pstmt.setString(2, query);
            pstmt.setString(3, query);
            try (ResultSet rs = pstmt.executeQuery()) {
                while (rs.next()) lista.add(mapearCliente(rs));
            }
        }
        return lista;
    }

    public boolean existeDocumento(String documento, int idExcluir) throws SQLException {
        String sql = "SELECT COUNT(*) FROM clientes WHERE documento = ? AND activo = TRUE AND id != ?";
        try (Connection conn = ConexionDB.getConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, documento);
            pstmt.setInt(2, idExcluir);
            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) return rs.getInt(1) > 0;
            }
        }
        return false;
    }

    private Cliente mapearCliente(ResultSet rs) throws SQLException {
        return new Cliente(
            rs.getInt("id"), 
            rs.getString("nombre"), 
            rs.getString("apellido"),
            rs.getString("documento"), 
            rs.getString("telefono"), 
            rs.getString("correo"), 
            rs.getString("domicilio"),
            rs.getBoolean("activo")
        );
    }
}
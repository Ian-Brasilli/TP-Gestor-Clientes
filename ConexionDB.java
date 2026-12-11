package conexion;

/**
 * @author IAN-B
 * @version ZX
 * Archivo que conecta a la base de datos
 */

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = "jdbc:mysql://localhost:3306/gestor_clientes";
    private static final String USER = "root";
    private static final String PASS = ""; 

    public static Connection getConexion() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASS);
    }
}
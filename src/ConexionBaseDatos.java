import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionBaseDatos {

    // Dirección de nuestra base de datos.
    private static final String URL = "jdbc:mysql://localhost:3306/stockmanager";

    // Usuario de MySQL.
    private static final String USUARIO = "root";

    // Obtenemos la contraseña desde una variable de entorno.
    private static final String CONTRASENA = System.getenv("DB_PASSWORD");

    // Establecemos y devolvemos la conexión.
    public static Connection obtenerConexion() throws SQLException {

        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}



import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexionDB {
    private static final String URL = 
        "jdbc:mysql://localhost:3306/tienda_inventario" 
        + "?useSSL=false&serverTimezone=UTC&allowPublicKeyRetrieval=true";
    private static final String USUARIO = "root";
    // La contraseña NO va en el código: se lee de la variable de entorno DB_PASS
    private static final String CONTRASENA = System.getenv().getOrDefault("DB_PASS", "");

    public static Connection obtener() throws SQLException {
        return DriverManager.getConnection(URL, USUARIO, CONTRASENA);
    }
}
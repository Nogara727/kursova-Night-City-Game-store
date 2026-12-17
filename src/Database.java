
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Database {

    // Nastroiki za vruzka s bazata danni
    private static final String URL =
            "jdbc:sqlserver://127.0.0.1:1433;"
            + "databaseName=GameStore;"
            + "integratedSecurity=true;"
            + "encrypt=true;"
            + "trustServerCertificate=true;";

    // Vruzka s bazata danni
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}

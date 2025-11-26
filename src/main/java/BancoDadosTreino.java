import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class BancoDadosTreino {


    public static Connection getConnection() {
        Connection conn = null;
        Properties connectionsProps = new Properties();
        connectionsProps.put("user", "root");
        connectionsProps.put("password", "admin");
        String url = ("jdbc:mysql://localhost:3306/javatreino");

        try {

            conn = DriverManager.getConnection(url, connectionsProps);
            IO.println("Connect DataBase");

        } catch (
                SQLException e) {
            IO.println(e.getMessage());
        }
        return conn;
    }



}

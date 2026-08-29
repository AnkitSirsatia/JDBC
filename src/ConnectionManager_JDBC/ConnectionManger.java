package ConnectionManager_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConnectionManger {

    private static  final  String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
    private static  final  String username = "null";
    private static  final  String password = "null";

    public static Connection getConnection() throws SQLException {
//        Connection connection = DriverManager.getConnection(url,username,password);
//        return connection;
        return DriverManager.getConnection(url,username,password); // --> we return Direct
    }
}

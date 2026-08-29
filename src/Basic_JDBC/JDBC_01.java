package Basic_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;


public class JDBC_01 {
    static void main(String[] args) {

        //Boiler Plate code of JDBC

        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";

        try (Connection connection = DriverManager.getConnection(url, username, password))
        {
            System.out.println("Database connected!");
            connection.close(); // --> we use try-resource
        } catch (SQLException e) {
            System.out.println(e);
        }

    }
}

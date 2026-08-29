package Basic_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_02 {
    static void main(String[] args) {


        // Statement
        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";
//        String username = System.getenv("DB_USERNAME");
//        String password = System.getenv("DB_PASSWORD");

        try {
            Connection connection = DriverManager.getConnection(url, username, password
            );
            System.out.println("Database connected!");
            Statement statement = connection.createStatement();
            String query = "SELECT * FROM emp";
            statement.executeQuery(query); // --> this will return whole sql table or table type value, we don't anything to hold that valve here.
            System.out.println("Statement process completed");
            // for reading data we will use ResultSet : ResultSet is a JDBC interface that represents the data returned by a SQL SELECT query.
            // see in Basic_JDBC.JDBC_03
        } catch (SQLException e) {
            System.out.println(e);
        }

    }
}

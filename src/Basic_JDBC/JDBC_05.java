package Basic_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_05 {
    static void main(String[] args) {

        // Update statement with Statement.executeUpdate();
        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";

        try(Connection connection = DriverManager.getConnection(url,username,password)){

            Statement statement = connection.createStatement();
            String qurey = "UPDATE emp SET desg='CFO' WHERE id=105";
            statement.executeUpdate(qurey);
            System.out.println("successfully done");


        }catch(SQLException e){
            System.out.println("Error: "+e);
        }

    }
}

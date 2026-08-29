package Basic_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class JDBC_04 {
    static void main(String[] args) {

        // Create statement with Statement.executeUpdate();
        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";
        try(Connection connection = DriverManager.getConnection(url,username,password)){
            Statement statement = connection.createStatement();
            String qurey = "INSERT INTO emp (id,name,salary,doj,desg) VALUES(107,'Harsh Deja',19000,'2000-12-1','Product manager')";
            int rowNum  = statement.executeUpdate(qurey);
            System.out.println("successfully done");
            System.out.println(rowNum);

        }catch(SQLException e){
            System.out.println("Error: "+e);
        }

    }
}

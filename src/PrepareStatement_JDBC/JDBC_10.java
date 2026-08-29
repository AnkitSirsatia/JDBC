package PrepareStatement_JDBC;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class JDBC_10 {
    static void main(String[] args) {
        // Update statement with PreparedStatement.executeUpdate();

        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";

        String query = "DELETE FROM students WHERE id=?";
        try(Connection connection = DriverManager.getConnection(url,username,password);
            PreparedStatement ps = connection.prepareStatement(query)
        ){
            ps.setInt(1,104);
            int rows = ps.executeUpdate();
            System.out.println("done row :"+rows);
        }catch(SQLException e){
            System.out.println("Error: "+e);
        }

    }
}

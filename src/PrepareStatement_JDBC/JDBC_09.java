package PrepareStatement_JDBC;

import java.sql.*;

public class JDBC_09 {
    static void main(String[] args) {

        // Update statement with PreparedStatement.executeUpdate();

        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";


        try(Connection connection = DriverManager.getConnection(url,username,password)){
            String query = "UPDATE students SET marks=? WHERE id=?";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1,75);
            ps.setInt(2,104);
            ps.executeUpdate();
            System.out.println("done");
        }catch(SQLException e){
            System.out.println("Error: "+e);
        }

    }
}

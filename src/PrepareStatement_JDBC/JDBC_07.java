package PrepareStatement_JDBC;

import java.sql.*;

public class JDBC_07 {
    static void main(String[] args) {

        // Create statement with PreparedStatement.executeUpdate();
        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";


        try(Connection connection = DriverManager.getConnection(url,username,password)){
            String query = "INSERT INTO students(id,name,marks) VALUES(?,?,?)";
            PreparedStatement ps = connection.prepareStatement(query);
            ps.setInt(1,104);
            ps.setString(2,"Vikas");
            ps.setInt(3,55);
            ps.executeUpdate();
            System.out.println("done");
        }catch(SQLException e){
            System.out.println("Error: "+e);
        }

    }
}

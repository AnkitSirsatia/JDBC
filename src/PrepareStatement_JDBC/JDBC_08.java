package PrepareStatement_JDBC;

import java.sql.*;

public class JDBC_08 {
    static void main(String[] args) {


        // Read statement with PreparedStatement.executeUpdate();
        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";

        String query = "SELECT * FROM students";
        try(Connection connection = DriverManager.getConnection(url,username,password)){
            PreparedStatement ps = connection.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int marks = rs.getInt("marks");
                System.out.println(id+" "+name+" "+marks);
            }

        }catch(SQLException e){
            System.out.println("Error: "+e);
        }

    }
}

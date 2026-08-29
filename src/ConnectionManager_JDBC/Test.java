package ConnectionManager_JDBC;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Test {
    static void main(String[] args) {
        String q = "SELECT * FROM students";
        try(Connection connection = ConnectionManger.getConnection(); PreparedStatement ps = connection.prepareStatement(q)){
            ResultSet rs = ps.executeQuery();
            while(rs.next()){
                int id = rs.getInt("id");
                String name = rs.getString("name");
                int marks = rs.getInt("marks");
                System.out.println(id+" "+name+" "+marks);
            }


        }catch(SQLException e ){
            System.out.println(e);
        }


    }

}

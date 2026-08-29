package Basic_JDBC;

import java.sql.*;

public class JDBC_03 {
    static void main(String[] args) {
        // Statement
        String url = "jdbc:mysql://localhost:3306/myfirstdatabase";
        String username = "null";
        String password = "null";
//        String username = System.getenv("DB_USERNAME");
//        String password = System.getenv("DB_PASSWORD");

        // read statement with statement.executeQuery() and resultset

        try {
            Connection connection = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected!");

            Statement statement = connection.createStatement();

            String query = "SELECT * FROM emp"; //-> DML query

            ResultSet rs = statement.executeQuery(query); //--> result set

            while(rs.next()){
                int ID = rs.getInt("id");
                String NAME = rs.getString("name");
                double SALARY = rs.getDouble("salary");
                Date DATE = rs.getDate("doj");
                String DESG = rs.getString("desg");

                System.out.println(ID+" "+NAME+" "+SALARY+" "+DATE+" "+DESG);

            }
        } catch (SQLException e) {
            System.out.println(e);
        }
    }
}

package Basic_Transaction;

import ConnectionManager_JDBC.ConnectionManger;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class JDBC_11 {

    // this method will check the balance of sender before Initiate transaction

    static boolean isSufficient(Connection connection , int account_number , double amount){
        String query = "SELECT balance FROM account WHERE account_number = ?";
        try(PreparedStatement ps = connection.prepareStatement(query)){
            ps.setInt(1,account_number);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                double current_balance = rs.getDouble("balance");
                if(current_balance>=amount) {
                    return true;
                }
            }
        }catch(SQLException e){
            System.out.println(e);
        }
        return false;
    }

    // this only works for fixed values ,This only for learning of commit and rollbacks
    static void main(String[] args) {
        String debit_query = "UPDATE account SET balance = balance - ? WHERE account_number = ?";
        String credit_query = "UPDATE account SET balance = balance + ? WHERE account_number = ?";
        try (Connection connection = ConnectionManger.getConnection(); PreparedStatement ps_debit_query = connection.prepareStatement(debit_query); PreparedStatement ps_credit_query = connection.prepareStatement(credit_query)) {
            connection.setAutoCommit(false);
            ps_debit_query.setInt(2,1021);
            ps_debit_query.setDouble(1,500);
            ps_credit_query.setInt(2,1022);
            ps_credit_query.setDouble(1,500);
            if(isSufficient(connection,1021,500)){
                int rowDebit = ps_debit_query.executeUpdate();
                int rowCredit = ps_credit_query.executeUpdate();
                if(rowDebit == 1 && rowCredit == 1){
                    connection.commit();
                    System.out.println("Transfer is successful");
                }else {
                    connection.rollback();
                }

            }else{
                System.out.println("Insufficient Bank balance Balance");
                connection.rollback();
            }


        } catch (SQLException e) {
            System.out.println("Bank Server is not responding... Try later");

        }
    }
}

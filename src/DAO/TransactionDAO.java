package DAO;
import java.util.ArrayList;
import java.sql.*;
import java.time.LocalDateTime;

import wallet.*;
public class TransactionDAO {
    private String url = "jdbc:mysql://localhost:3306/mysql";
    private String user = "root";
    private String pass = "_Shiva123@";
    //private Connection con;
     
    public void addTransaction(Transaction t , Users u){
        // LocalDateTime now = LocalDateTime.now();
        // Timestamp datetime = Timestamp.valueOf(now);
        //TransactionDAO dao = new TransactionDAO(null, null, null);
        try(Connection con = DriverManager.getConnection(url,user,pass)){

            String sql = "Insert into Transaction_history (Money,cORd, user_id)values(?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            //ps.setTimestamp(1, t.getDTimestamp());
            ps.setDouble(1, t.getTransactionMoney());
            ps.setString(2, t.gettransactionType());
            //ps.setString(4, t.getTransaction());
            ps.setInt(3,u.getuserId());
            ps.executeUpdate();
            con.close();
            System.out.println("t added");
        }catch(SQLException e){
            e.printStackTrace();
        }    
    }
    public ArrayList<Transaction> displayTransaction(Users u) throws Exception{
        ArrayList<Transaction> item = new ArrayList<> ();
        //TransactionDAO dao = new TransactionDAO(null, null, null);
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            int id = u.getuserId();
            String  sql = "Select * from Transaction_history where user_id = ?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1,id);
            ResultSet rs = st.executeQuery();
            while(rs.next()){
                Transaction t = new Transaction(rs.getTimestamp("Date_time"),rs.getInt("TransactionId"),rs.getDouble("Money"),rs.getString("cORd"));
                item.add(t);
            }
            con.close();
            return item;
        }catch(SQLException e){
            e.printStackTrace();
        }
        return item;
    }
}

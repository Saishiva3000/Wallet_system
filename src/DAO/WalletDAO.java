package DAO;

import java.sql.*;
import ExceptionHandling.*;
import wallet.*;

public class WalletDAO {
    String url =  "jdbc:mysql://localhost:3306/mysql";
    String user = "root";
    String pass = "_Shiva123@";
    public void addWallet(Wallet w , Users u){
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            String sql = "insert into wallet (balance , user_id) values (? ,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setDouble(1,0);
            ps.setInt(2,u.getuserId());
            ps.executeUpdate();
            con.close();
            System.out.println("wallet added");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void addMoney(Wallet w , double amount , Users  u) throws InvalidAmountException{
        if(amount<=0){
            throw new InvalidAmountException("");
        }
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            try{
                con.setAutoCommit(false);
                String sql = "Update wallet set balance = balance + ? where user_id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setDouble(1,amount);
                ps.setInt(2,u.getuserId());
                ps.executeUpdate();
                con.commit();
                System.out.println("credited");
            }
            catch(Exception e){
                con.rollback();
                e.printStackTrace();
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void withdraw(Wallet w , double amount , Users u) throws InvalidAmountException , InsufficientBalanceException{
        if(amount>w.getBalance(u)){
            throw new InsufficientBalanceException("");
        }
        if(amount<=0){
            throw new InvalidAmountException("");
        }
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            try{
                con.setAutoCommit(false);
                String sql = "Update wallet set balance = balance - ? where user_id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setDouble(1,amount);
                ps.setInt(2,u.getuserId());
                ps.executeUpdate();
                con.commit();
                System.out.println("decited");
            }
            catch(Exception e){
                con.rollback();
                e.printStackTrace();
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public void transfer(Wallet w1 , Wallet w2 , double amount ,Users u1 , Users u2) throws InvalidAmountException , InsufficientBalanceException , UsernotFoundException{
        if(w1.equals(w2)){
            throw new UsernotFoundException("");
        }
        if(amount>w1.getBalance(u1)){
            throw new InsufficientBalanceException("");
        }
        if(amount<=0){
            throw new InvalidAmountException("");
        }
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            try{
                con.setAutoCommit(false);
                String sql = "Update wallet set balance = balance - ? where user_id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setDouble(1,amount);
                ps.setInt(2,u1.getuserId());
                ps.executeUpdate();

                String sql1 = "Update wallet set balance = balance + ? where user_id = ?";
                PreparedStatement ps1 = con.prepareStatement(sql1);
                ps1.setDouble(1,amount);
                ps1.setInt(2,u2.getuserId());
                ps1.executeUpdate();
                con.commit();
            }catch(Exception e){
                con.rollback();
                e.printStackTrace();
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public Wallet searchWallet(Users u){
        Wallet w = null;
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            String sql = "SELECT * FROM wallet where user_id=?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1,u.getuserId());
            //st.executeUpdate();
            ResultSet rs = st.executeQuery();
             if(rs.next()){
                w = new Wallet(rs.getInt("wallet_id"),rs.getDouble("balance"));
             }
            System.out.println("wallet found");
        }catch(SQLException e){
            e.printStackTrace();
        }
        return w;
    }
    public double getBalance(Users u){
        double balance = 0;
        try(Connection con = DriverManager.getConnection(url, user, pass)){
            String sql = "select * from wallet where user_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1,u.getuserId());
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                balance = rs.getDouble("balance");
            }
        }catch(SQLException e){
            e.printStackTrace();
        }
        return balance;
    }
}

package DAO;

import wallet.*;

import java.sql.*;

public class UserDAO {
    String url = "jdbc:mysql://localhost:3306/mysql";
    String user = "root";
    String pass =  "_Shiva123@";
    static{
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            System.out.println("connection succesfull");
        }catch(ClassNotFoundException e){
            e.printStackTrace();
        }
    }

    public void addUser(Users u){
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            String sql = "Insert into users (user_id ,user_name) values (?, ?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, u.getuserId());
            ps.setString(2,u.getName());
            ps.executeUpdate();
            con.close();
            System.out.println("user added to db");
        }catch(SQLException e){
            e.printStackTrace();
        }
    }
    public Users getUser(int id){
        Users u = new Users();
        try(Connection con = DriverManager.getConnection(url,user,pass)){
            String sql = "select * from users where user_id = ?";
            PreparedStatement st = con.prepareStatement(sql);
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if(rs.next()){
                u = new Users(rs.getInt("user_id") , rs.getString("user_name"));
            }    
            return u;
        }catch(SQLException e){
            e.printStackTrace();
        }
        return u;
    }
    // public int getId(Users u){
    //     try(Connection con = DriverManager.getConnection(url, user, pass)) {
            
    //     } catch (Exception e) {
    //         // TODO: handle exception
    //     }
    // }
    
}

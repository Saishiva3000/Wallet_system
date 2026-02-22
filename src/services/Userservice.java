package services;

import DAO.UserDAO;
import wallet.Users;

public class Userservice {
    
    private UserDAO uDao;

    public Userservice(){
        uDao = new UserDAO();
    }
    
    public void addUser(Users u){
        uDao.addUser(u);
    } 

    public Users getUser(int id){
        return uDao.getUser(id);
    }

}

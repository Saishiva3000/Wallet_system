package services;

import java.util.ArrayList;

import DAO.TransactionDAO;
import DAO.WalletDAO;
import ExceptionHandling.InsufficientBalanceException;
import ExceptionHandling.InvalidAmountException;
import wallet.Transaction;
import wallet.Users;
import wallet.Wallet;

public class WalletService {
    private WalletDAO wDao;
    private TransactionDAO tDao;
    private ArrayList<Transaction> item;

    public WalletService(){
        wDao = new WalletDAO();
        tDao = new TransactionDAO();
    }

    public void addWallet(Wallet w , Users u){
        wDao.addWallet(w, u);
    }

    public Double getBalance(Users u){
        return wDao.getBalance(u);
    }

    public void addTransaction(Transaction t , Users u){
        tDao.addTransaction(t, u);
    }
 

    public Wallet searchWallet(Users u){
       return wDao.searchWallet(u);
    }

    public void credit(Users u ,double Money , Wallet w){
        try{
            //Wallet w = wDao.searchWallet(u.getuserId());
            wDao.addMoney(w, Money ,u);
            Transaction t = new Transaction( Money, "CREDIT");
            tDao.addTransaction(t ,u);
        }catch(InvalidAmountException e){
            e.getMessage();
        }
       
    }
    public void debit(Users u, double Money , Wallet w){
         try{
            //Wallet w = wDao.searchWallet(u.getuserId());
            wDao.withdraw(w, Money , u);
            Transaction t = new Transaction( Money, "DEBITED");
            tDao.addTransaction(t,u);
        }catch(InvalidAmountException | InsufficientBalanceException e){
            e.getMessage();
        }
    }

    public ArrayList<Transaction> getTransaction( Users u){
       try {
        item = tDao.displayTransaction(u);
        int i=0;
        System.out.println(item.get(i));
       } catch (Exception e) {
        // TODO: handle exception
       }
       return item;
    }
    
}

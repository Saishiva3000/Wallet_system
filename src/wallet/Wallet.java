package wallet;

import java.sql.SQLException;

// import ExceptionHandling.InsufficientBalanceException;
// import ExceptionHandling.InvalidAmountException;
// import ExceptionHandling.TransactionLimitExceededException;
import ExceptionHandling.*;
import services.WalletService;

public class Wallet {
    private int wallet_id;
    private double balance;
    private WalletService ws = new WalletService();
    //private Users user;
    public Wallet(){
        this.balance =0;
    }
    public Wallet(int id , double balance ){
        this.wallet_id = id;
        this.balance = balance;
    }

    public double getBalance(Users u){    
        return  ws.getBalance(u);
    }
    public int getWalletid(){
        return wallet_id;
    }
//     public int getuserId(){
//         return user.getuserId();
//     }
 }

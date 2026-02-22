package wallet;

import services.WalletService;

public class Users {
    private Wallet wallet;
    private int userid;
    private String Name;
    private Transaction t;
    private String phone;
    private WalletService ws = new WalletService();
    public Users(int id ,String Name){
        this.userid = id;
        this.Name = Name;
        //this.phone = phone;
        wallet = new Wallet();
        t = new Transaction();
    }

    public Users(){}
    
    public int getuserId(){
        return this.userid;
    }
    public String getName(){
        return this.Name;
    }

    public void addWallet(){
        ws.addWallet(wallet, this);   
    }
    
    public void addTransaction(){
        ws.addTransaction(t, this);
    }
}

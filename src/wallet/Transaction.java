package wallet;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.sql.Timestamp;
public class Transaction {
    //private Wallet wallet;
    private Timestamp DateTime;
    private int TransactionId;
    private double money;
    private String Type;
    private String transaction;
    //static int i=0;

    // private Wallet wallet;
    // private Users user;

    Transaction(){}
    
    public Transaction(Timestamp DateTime , int id, double money , String type ){
        this.DateTime = DateTime;
        this.money = money;
        this.Type = type;
        this.TransactionId =id;
    }
    public Transaction(double Money , String type){
        this.money = Money;
        this.Type = type;
    }

// getter setter 
    public Timestamp time(){
        return this.DateTime;
    }
     
    public int getID(){
        return this.TransactionId;
    }
    // public Timestamp getDTimestamp(){
    //     LocalDateTime now = LocalDateTime.now();
    //     Timestamp datetime = Timestamp.valueOf(now);
    //     return this.datetime;
    // }
    public double getTransactionMoney(){
        return this.money;
    }
    public String gettransactionType(){
        return this.Type;
    }
    public String getTransaction(){
        return transaction;
    }
    public void setType(String s){
        this.Type = s;
    }
    public void setTransaction(String s){
        this.transaction = s;
     }
    //  public int getuserId(){
    //     return user.getuserId();
    // }
    @Override
    public String toString(){
        return TransactionId + "  |  " +DateTime + "  |  " + money + "  |   " +  Type;
    }
}

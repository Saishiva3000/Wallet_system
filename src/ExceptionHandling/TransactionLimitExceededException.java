package ExceptionHandling;

public class TransactionLimitExceededException extends Exception{
    public TransactionLimitExceededException(String s){
        super(s);
    }
}

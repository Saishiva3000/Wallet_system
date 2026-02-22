package ExceptionHandling;

public class InsufficientBalanceException extends Exception{
    public InsufficientBalanceException(String messege){
        super(messege);
    }
}

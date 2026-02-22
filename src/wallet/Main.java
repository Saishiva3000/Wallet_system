package wallet;

import java.util.ArrayList;
import java.util.Scanner;

import services.*;
import wallet.*;

public class Main extends Object{
    public static void main(String[] args) {
        int choice ;
        Scanner in = new Scanner(System.in);
         WalletService ws = new WalletService();
         Wallet w = new Wallet();
         Users u = new Users();
         Userservice us = new Userservice();
         ArrayList<Transaction> item ;
        do{
            System.out.println("1 . create wallet");
            System.out.println("2 . login");
            System.out.println("3. check balance");
            System.out.println("4. add money");
            System.out.println("5 . withdraw money");
            System.out.println("6 . get transaction history");
            System.out.println("0 . exit");
            System.out.println("enter choice");
            choice = in.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("enter name");
                    String name = in.next();
                    System.out.println("enter id");
                    int id = in.nextInt();
                    Users user = new Users(id ,name);
                    System.out.println("wallet created where user id   " + id);
                    us.addUser(user);
                    ws.addWallet(w, user);
                    break;
                case 2:
                    System.out.println("user_id");
                    int userid = in.nextInt();
                    System.out.println("user name");
                    String username =in.next();
                    u = us.getUser(userid);
                    if(u==null){
                        System.out.println("user not found");
                    }
                    w =ws.searchWallet(u); 
                    if(w==null){
                        System.out.println("wallet not found");
                    } 
                    break;
                case 3:
                    System.out.println("BALANCE   " + w.getBalance(u));
                    break;
                case 4:
                    System.out.println("enter amount");
                    double Money = in.nextDouble();
                    ws.credit(u, Money, w);
                    break;
                case 5:
                    System.out.println("enter amount");
                    double money = in.nextDouble();
                    ws.debit(u, money, w);
                    break;
                case 6:
                    int i=0;
                    item = ws.getTransaction(u);
                     while(i<item.size()){
                        System.out.println(item.get(i));
                        System.out.println();
                        i++;
                     }
                    break;
                case 0:
                    System.out.println("exit");
                    break;
                default:
                    break;
            }
        }while(choice!=0);
    }

     

}

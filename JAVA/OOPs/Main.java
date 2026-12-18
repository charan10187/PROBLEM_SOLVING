/**
 * Bankaccount
*/
import java.util.Scanner;
class BankAccount {

    private String accountHolder;
    private int balance;

    BankAccount(String accountHolder , int balance){

        this.accountHolder=accountHolder;
        this.balance=balance;

    }
    void deposit(int amount){
        // this.amount=amount;
        balance+=amount;
    }
    void withdrawal(int amount){
        if (balance>=amount){
            balance-=amount;
        }
    }
     int getBalance() {
        return balance;
    }
}
public class Main{
    public static void main(String [] args){

        Scanner sc= new Scanner(System.in);
        
        BankAccount acc = new BankAccount("charan",1000);

        acc.deposit(500);
        acc.withdrawal(200);
        System.out.println(acc.getBalance());
        while(true){

        }



    }

}  
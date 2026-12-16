/**
 * Bankaccount
 */
class BankAccount {

    private String accountHolder;
    private Double balance;

    BankAccount(String accountHolder , double balance){

        this.accountHolder=accountHolder;
        this.balance=balance;

    }
    void deposit(Double amount){
        // this.amount=amount;
        balance+=amount;
    }
    void withdrawal(Double amount){
        if (balance>=amount){
            balance-=amount;
        }
    }
     double getBalance() {
        return balance;
    }
}

public class Main{
    public static void main(String [] args){

        BankAccount acc = new BankAccount("charan",1000);

        acc.deposit(500.0);
        acc.withdrawal(200.0);
        System.out.println(acc.getBalance());



    }

}
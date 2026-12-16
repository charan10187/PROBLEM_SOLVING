/**
 * Bankaccount
 */
class Details {

    String Name;
    Double balance;

    public String accountHolder(String Name, Double balance){

        this.Name=Name;
        this.balance=balance;

    }
    public deposit(Double amount){
        // this.amount=amount;
        balance+=amount;
        return amount;
    }
    public withdrawal(Double amount){
        if (balance>=amount){
            balance-=amount;
        }
    }
    public getBalance() {
        return balance;
    }
}

public class BankAccount{
    public static void main(String [] args){

        String Name ="Charan";
        Double balance=1000.00;

        Details eqr=new Details();

        System.out.println(eqr.accountHolder(Name, balance));
        System.out.println(eqr.deposit(500));
        System.out.println(eqr.withdrawal(200));
        System.out.println(getBalance());


    }

}
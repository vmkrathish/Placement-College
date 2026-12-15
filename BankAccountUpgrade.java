import java.util.*;



class BankAccount{
    int accountNumber;
    String holderName;
    double balance;
}


class SavingsAccount extends BankAccount{
    void withdraw(double withdrawal_amt){
        if (balance < 1000){
            System.out.println("The account balance was minimum, withdrawal was declined");
        }

        else if( balance < withdrawal_amt){
            System.out.println("The account balance was minimum than the withdrawal range");
        }
        else{
            balance -= withdrawal_amt;
            System.out.println("The amount " + withdrawal_amt + " was debited successfully." );
            System.out.println("Available balance: " + balance );
            
        }
    }

    void creditInterest(int rate){
        double amt;
        amt = balance * rate * 0.01;
        balance += amt;
        System.out.println("The credit amount : " + amt + " for " + rate + "% was credited successfully." );
        System.out.println("Available balance: " + balance );

    }

}

public class BankAccountUpgrade{
    public static void main(String[] args){
        SavingsAccount s = new SavingsAccount();
        s.accountNumber = 123456789;
        s.holderName = "Rathish";
        s.balance = 500;

        s.withdraw(200);

        s.balance=10000;
        s.withdraw(11000);

        s.withdraw(200);

        s.creditInterest(5);


        
    }
}
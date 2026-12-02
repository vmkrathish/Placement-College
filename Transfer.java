
import java.util.*;


class Transfer{
    long accountNumber;
    double amount;
    int account;
    String upiId;
    String mobileNumber;
    boolean isImmediate;
    
    String accountHolder;
    int pin;
    double balance;


    Transfer(double balance, String accountHolder, int pin){
        this.balance = balance;
        this.accountHolder = accountHolder;
        this.pin = pin;
    }

    void neft(long accountNumber, double amount){
        System.out.println("NEFT Transfer Successful. Account Number: " + accountNumber + " , Amount: " + amount);
        balance -=  amount;
        System.out.println("Balance: " + balance);

    }


    void upi(String upiId, double amount){
        if (amount > 100000) {
            System.out.println("UPI Transfer Rejected: Amount exceeds limit. Transaction failed.");
        }
        else {
            System.out.println("UPI Transfer Successful. UPI ID: " + upiId + " , Amount: " + amount);
            balance -=  amount;
            System.out.println("Balance: " + balance);

        }
    }

    void imps(String mobileNumber, double amount, boolean isImmediate){
        if (isImmediate) {
            System.out.println("IMPS Transfer Successful. Mobile Number: " + mobileNumber + " , Amount: " + amount );
            
            balance = balance - (5 + amount * 0.18); 
            System.out.println("Detects an additional 5 rs + 18% gst from the amount. Balance: " + balance);
        } else {
            System.out.println("The transaction now converted IMPS into NEFT");

            System.out.print("Enter the account number: ");
            Scanner sc1 = new Scanner(System.in);
            long accountNumber = sc1.nextLong();
            
            neft(accountNumber, amount);

        }
    }


    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Transfer transfer = new Transfer(200000, "Rathish", 1819);
    
        while (true){

            System.out.print("Enter pin: ");
            int getPin = sc.nextInt();
            if (getPin == transfer.pin){
                System.out.println("Welcome " + transfer.accountHolder + ". Your current account balance is: " + transfer.balance);
                break;
            }
            else{
                System.out.println("Invalid pin. Please try again.");
                continue;
            }
        }

        while (true) {

            System.out.print("\n\nEnter the payment method (1 = NEFT, 2 = UPI, 3 = IMPS, 4 = Exit): ");
            int paymentMethod = sc.nextInt();

            if (paymentMethod == 1) {

                System.out.print("Enter the account number: ");
                long accountNumber = sc.nextLong();
                
                System.out.print("Enter the amount: ");
                double amount = sc.nextDouble();
                transfer.neft(accountNumber, amount);
            }
            
            else if (paymentMethod == 2) {
                System.out.print("Enter the UPI ID: ");
                String upiId = sc.next();
                System.out.print("Enter the amount: ");
                double amount = sc.nextDouble();
                transfer.upi(upiId, amount);
            }
            
            else if (paymentMethod == 3) {
                System.out.print("Enter the Mobile Number: ");
                String mobileNumber = sc.next();
                System.out.print("Enter the amount: ");
                double amount = sc.nextDouble();
                System.out.print("Is the transfer immediate? (true/false): ");
                boolean isImmediate = sc.nextBoolean();
                transfer.imps(mobileNumber, amount, isImmediate);
            }

            else if (paymentMethod == 4) {
                System.out.println("Exiting the program. Thank you for using our services.");
                break;
            }
            
            else {
                System.out.println("Invalid payment method entered. Please try again.");
            }
        }
    }

}
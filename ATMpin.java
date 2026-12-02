import java.util.*;

class ATMpin {

    private int secretPin = 1819;
    int wrongAttempts;          
    public long cardNumber;    

    // private helper method
    private boolean validatePin(int enteredPin) {
        if (enteredPin == secretPin) {
            System.out.println("PIN validation successful.");
            wrongAttempts = 0;
            return true;
        } else {
            wrongAttempts++;
            System.out.println("Incorrect PIN. Attempt " + wrongAttempts + " of 3.");
            if (wrongAttempts >= 3) {
                System.out.println("Card blocked due to 3 incorrect attempts.");
            }
            return false;
        }
    }

    // default (package-private) method
    void resetAttempts() {
        wrongAttempts = 0;
        System.out.println("Attempt counter reset.");
    }

    // public method
    public boolean checkPin(int enteredPin) {
        return validatePin(enteredPin);
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ATMpin atm = new ATMpin();

        System.out.print("Enter your card number: ");
        atm.cardNumber = sc.nextLong();

        while (true) {
            System.out.print("Enter your PIN: ");
            int enteredPin = sc.nextInt();

            if (atm.checkPin(enteredPin)) {
                System.out.println("Access granted for card: " + atm.cardNumber);
                break;
            }

            if (atm.wrongAttempts >= 3) {
                System.out.println("Your card has been blocked. Please contact the bank.");
                break;
            }
        }

        sc.close();
    }
}
package assignment;
                                          //p31
import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class program31 {
	public static void main(String[] args) {
        int balance = 2000;
        Scanner sc = new Scanner(System.in);

        System.out.println("Account balance is: " + balance);
        System.out.print("Enter withdraw amount: ");
        int withdrawAmount = sc.nextInt();
        
        try {
            
            if (withdrawAmount > balance) {
                int deficit = withdrawAmount - balance;
                throw new InsufficientBalanceException("Sorry, insufficient balance, you need more " + deficit + " Rs. To perform this transaction.");
            } else {
                balance -= withdrawAmount;
                System.out.println("Transaction successful!");
                System.out.println("Remaining balance: " + balance);
            }
        } catch (InsufficientBalanceException e) {
            
            System.out.println(e.getMessage());
        } finally {
            sc.close();
        }
    }
}


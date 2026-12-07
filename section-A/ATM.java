import java.util.Scanner;
public class ATM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double minimumBalance = 1000;
        System.out.print("Enter account balance: ");
        double balance = sc.nextDouble();
        System.out.print("Enter withdrawal amount: ");
        double amount = sc.nextDouble();
        if (balance < minimumBalance) {
            System.out.println("Account balance is below minimum balance");
        } else if (amount <= 0) {
            System.out.println("Invalid withdrawal amount");
        } else if (amount > balance) {
            System.out.println("Insufficient balance");
        } else if (balance - amount < minimumBalance) {
            System.out.println("Minimum balance of Rs.1000 must be maintained");
        } else {
            balance = balance - amount;
            System.out.println("Withdrawal successful!");
            System.out.println("Withdrawn Amount: Rs." + amount);
            System.out.println("Remaining Balance: Rs." + balance);
        }
        sc.close();
    }
}

import java.util.Scanner;
public class BankManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your account number:");
        double accountNumber = sc.nextDouble();
        System.out.println("Enter your account balance:");

        double balance = sc.nextDouble();
        System.out.println("1. Deposit\n2. Withdraw\n3. Check Balance 4. Exit");
        System.out.println("Enter your choice:");
        int choice = sc.nextInt();
        switch (choice) {
            case 1:
                System.out.println("Enter amount to deposit:");
                double depositAmount = sc.nextDouble();
                balance += depositAmount;
                System.out.println("New balance is: " + balance);
                break;
            case 2:
                System.out.println("Enter amount to withdraw:");
                double withdrawAmount = sc.nextDouble();
                if (withdrawAmount <= balance) {
                    balance -= withdrawAmount;
                    System.out.println("New balance is: " + balance);
                } else {
                    System.out.println("Insufficient balance.");
                }
                break;
            case 3:
                System.out.println("Current balance is: " + balance);
                break;
            case 4:
                System.out.println("Exiting the program.");
            default:
                System.out.println("Invalid choice.");
        }
        sc.close();
    }
}
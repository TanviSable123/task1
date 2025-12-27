import java.util.ArrayList;
import java.util.Scanner;

class ATM {
    private double balance;
    private ArrayList<String> transactionHistory;

    public ATM() {
        balance = 10000; // Default initial balance
        transactionHistory = new ArrayList<>();
    }

    public void showTransactionHistory() {
        System.out.println("\n----- Transaction History -----");
        if (transactionHistory.isEmpty()) {
            System.out.println("No transactions found.");
        } else {
            for (String transaction : transactionHistory) {
                System.out.println(transaction);
            }
        }
        System.out.println("-------------------------------\n");
    }

    public void deposit(double amount) {
        balance += amount;
        transactionHistory.add("Deposited: ₹" + amount);
        System.out.println("Successfully Deposited: ₹" + amount);
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            transactionHistory.add("Withdrawn: ₹" + amount);
            System.out.println("Withdrawal Successful: ₹" + amount);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public void transfer(double amount, String receiver) {
        if (amount <= balance) {
            balance -= amount;
            transactionHistory.add("Transferred: ₹" + amount + " to " + receiver);
            System.out.println("Successfully Transferred: ₹" + amount + " to " + receiver);
        } else {
            System.out.println("Insufficient Balance!");
        }
    }

    public double getBalance() {
        return balance;
    }
}

public class ATM_Interface {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Dummy login details
        String userId = "tanvi123";
        String userPin = "1234";

        System.out.println("------ Welcome to the ATM System ------");
        System.out.print("Enter User ID: ");
        String id = sc.nextLine();

        System.out.print("Enter PIN: ");
        String pin = sc.nextLine();

        // Login check
        if (id.equals(userId) && pin.equals(userPin)) {
            System.out.println("Login Successful!\n");

            ATM atm = new ATM();

            while (true) {
                System.out.println("ATM MENU:");
                System.out.println("1. Transaction History");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println("4. Transfer");
                System.out.println("5. Quit");
                System.out.print("Choose an option: ");

                int choice = sc.nextInt();

                switch (choice) {
                    case 1:
                        atm.showTransactionHistory();
                        break;

                    case 2:
                        System.out.print("Enter Withdraw Amount: ");
                        double wAmount = sc.nextDouble();
                        atm.withdraw(wAmount);
                        break;

                    case 3:
                        System.out.print("Enter Deposit Amount: ");
                        double dAmount = sc.nextDouble();
                        atm.deposit(dAmount);
                        break;

                    case 4:
                        sc.nextLine(); // clear buffer
                        System.out.print("Enter Receiver Name: ");
                        String receiver = sc.nextLine();
                        System.out.print("Enter Transfer Amount: ");
                        double tAmount = sc.nextDouble();
                        atm.transfer(tAmount, receiver);
                        break;

                    case 5:
                        System.out.println("Thank you for using the ATM System!");
                        System.exit(0);
                        break;

                    default:
                        System.out.println("Invalid Choice! Try again.");
                }
            }
        } else {
            System.out.println("Invalid User ID or PIN. Login Failed.");
        }
        sc.close();
    }
}

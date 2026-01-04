import java.util.ArrayList;
import java.util.Scanner;

public class Task_3 {
    static class User {
        private String userId;
        private int pin;
        private Account account;

        public User(String userId, int pin, Account account) {
            this.userId = userId;
            this.pin = pin;
            this.account = account;
        }

        public boolean validate(String id, int pin) {
            return this.userId.equals(id) && this.pin == pin;
        }

        public Account getAccount() {
            return account;
        }
    }

    // ---------- Account Class ----------
    static class Account {
        private double balance;
        private Transaction transaction = new Transaction();

        public Account(double balance) {
            this.balance = balance;
        }

        public void withdraw(double amount) {
            if (amount <= balance) {
                balance -= amount;
                transaction.add("Withdrawn: ₹" + amount);
                System.out.println("Withdrawal successful!");
            } else {
                System.out.println("Insufficient balance!");
            }
        }

        public void deposit(double amount) {
            balance += amount;
            transaction.add("Deposited: ₹" + amount);
            System.out.println("Deposit successful!");
        }

        public void transfer(double amount) {
            if (amount <= balance) {
                balance -= amount;
                transaction.add("Transferred: ₹" + amount);
                System.out.println("Transfer successful!");
            } else {
                System.out.println("Insufficient balance!");
            }
        }

        public void showTransactions() {
            transaction.show();
            System.out.println("Current Balance: ₹" + balance);
        }
    }

    // ---------- Transaction Class ----------
    static class Transaction {
        private ArrayList<String> history = new ArrayList<>();

        public void add(String record) {
            history.add(record);
        }

        public void show() {
            if (history.isEmpty()) {
                System.out.println("No transactions yet.");
            } else {
                System.out.println("---- Transaction History ----");
                for (String t : history) {
                    System.out.println(t);
                }
            }
        }
    }

    // ---------- ATM Class ----------
    static class ATM {
        private User user;
        private Scanner sc = new Scanner(System.in);

        public ATM(User user) {
            this.user = user;
        }

        public void start() {
            int choice;
            do {
                System.out.println("\n---- ATM MENU ----");
                System.out.println("1. Transaction History");
                System.out.println("2. Withdraw");
                System.out.println("3. Deposit");
                System.out.println("4. Transfer");
                System.out.println("5. Quit");
                System.out.print("Choose option: ");

                choice = sc.nextInt();

                switch (choice) {
                    case 1 -> user.getAccount().showTransactions();
                    case 2 -> withdraw();
                    case 3 -> deposit();
                    case 4 -> transfer();
                    case 5 -> System.out.println("Thank you for using ATM!");
                    default -> System.out.println("Invalid choice!");
                }
            } while (choice != 5);
        }

        private void withdraw() {
            System.out.print("Enter amount to withdraw: ");
            double amt = sc.nextDouble();
            user.getAccount().withdraw(amt);
        }

        private void deposit() {
            System.out.print("Enter amount to deposit: ");
            double amt = sc.nextDouble();
            user.getAccount().deposit(amt);
        }

        private void transfer() {
            System.out.print("Enter amount to transfer: ");
            double amt = sc.nextDouble();
            user.getAccount().transfer(amt);
        }
    }

    // ---------- Main Method ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Demo user
        User user = new User("Pooja123", 1234, new Account(10000));
        ATM atm = new ATM(user);

        System.out.print("Enter User ID: ");
        String id = sc.nextLine();

        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();

        if (user.validate(id, pin)) {
            atm.start();
        } else {
            System.out.println("Invalid User ID or PIN!");
        }
    }
}

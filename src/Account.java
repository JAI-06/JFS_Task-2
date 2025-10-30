//Create Class Account with data member as Balance. Create two constructors (no argument, and with argument) and perform following task
public class Account {
    double balance;
    // No-argument constructor
    public Account() {
        balance = 0.0;
    }
    // Parameterized constructor
    public Account(double initialBalance) {
        balance = initialBalance;
    }
    // Method to deposit amount
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount!");
        }
    }
    // Method to withdraw amount
    public void withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else if (amount > balance) {
            System.out.println("Insufficient balance!");
        } else {
            System.out.println("Invalid withdrawal amount!");
        }
    }
    // Method to display balance
    public void display() {
        System.out.println("Current Balance: " + balance);
    }
    // Main method for testing
    public static void main(String[] args) {
        // Using no-argument constructor
        Account acc1 = new Account();
        acc1.deposit(1000);
        acc1.withdraw(200);
        acc1.display();

        System.out.println();

        // Using parameterized constructor
        Account acc2 = new Account(5000);
        acc2.withdraw(1500);
        acc2.deposit(700);
        acc2.display();
    }
}

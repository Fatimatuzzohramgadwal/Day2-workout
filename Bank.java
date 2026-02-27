class ATM {
    private double balance;
    public ATM(double initialBalance) {
        if (initialBalance < 0) {
            System.out.println("Initial balance cannot be negative. Setting to 0.");
            this.balance = 0;
        } else {
            this.balance = initialBalance;
        }
    }
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: ₹" + amount);
        } else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
        } else if (amount > balance) {
            System.out.println("Insufficient balance. Withdrawal denied.");
        } else {
            balance -= amount;
            System.out.println("Withdrawn: ₹" + amount);
        }
    }
    public void checkBalance() {
        System.out.println("Current Balance: ₹" + balance);
    }
}

public class Bank {
    public static void main(String[] args) {
        ATM atm = new ATM(5000);
        atm.checkBalance();
        atm.withdraw(6000);
        atm.withdraw(2000);
        atm.checkBalance();
        atm.deposit(1500);
        atm.checkBalance();
    }
}

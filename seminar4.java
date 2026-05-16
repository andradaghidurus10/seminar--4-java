class InvalidAmountException extends Exception {
    public InvalidAmountException(String message) {
        super(message);
    }
}

class InsufficientFundsException extends Exception {
    public InsufficientFundsException(String message) {
        super(message);
    }
}

class BankAccount {
    private String iban;
    private String owner;
    private double balance;

    public BankAccount(String iban, String owner, double balance) throws InvalidAmountException {
        if (balance < 0) throw new InvalidAmountException("Initial balance cannot be negative");
        this.iban = iban;
        this.owner = owner;
        this.balance = balance;
    }

    public double getBalance() { return balance; }

    public void deposit(double amount) throws InvalidAmountException {
        if (amount <= 0) throw new InvalidAmountException("Deposit amount must be positive");
        balance += amount;
    }

    public void withdraw(double amount) throws InvalidAmountException, InsufficientFundsException {
        if (amount <= 0) throw new InvalidAmountException("Withdraw amount must be positive");
        if (amount > balance) throw new InsufficientFundsException("Not enough money");
        balance -= amount;
    }

    @Override
    public String toString() {
        return owner + " | " + iban + " | balance=" + balance;
    }
}

class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String iban, String owner, double balance, double interestRate)
            throws InvalidAmountException {
        super(iban, owner, balance);
        this.interestRate = interestRate;
    }

    public void addInterest() throws InvalidAmountException {
        deposit(getBalance() * interestRate / 100);
    }
}

public class BankApp {
    public static void main(String[] args) {
        try {
            BankAccount acc = new BankAccount("RO01", "Ana", 1000);
            acc.deposit(250);
            acc.withdraw(400);
            System.out.println(acc);

            SavingsAccount sav = new SavingsAccount("RO02", "Maria", 2000, 5);
            sav.addInterest();
            System.out.println(sav);

            acc.withdraw(99999);
        } catch (InvalidAmountException | InsufficientFundsException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}

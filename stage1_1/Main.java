package stage1_1;

import java.math.BigDecimal;

// custom checked exception
// Java forces the programmer to handle it using try-catch or 
// declare it using throws.
class InsuffientFundsException extends Exception {
    public InsuffientFundsException(String message) {
        super(message);
    }
}
// custom unchecked exception
// Why extends RuntimeException?
// Because we want an unchecked exception.

// Java does not force us to handle it using try-catch.
class InvalidAmountException extends RuntimeException {
    public InvalidAmountException(String message) {
        super(message);
    }
}

// account class
abstract class account {
    private String accountNumber;
    private BigDecimal balance;

    // constructer
    public account(String accountNumber, BigDecimal balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
    }

    // deposit money
    public void deposit(BigDecimal amount) {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                    "Deposit amount must be greater than zero");
        }
        balance = balance.add(amount);
        System.out.println("deposit succefully" + amount);

    }

    // withdraw
    // Notice throws InsufficientFundsException.
    // It tells Java that this method might generate a checked exception.
    public void withdraw(BigDecimal amount) throws InsuffientFundsException {
        if (amount.compareTo(BigDecimal.ZERO) <= 0) {
            throw new InvalidAmountException(
                    "Withdrawal amount must be greater than zero");
        }
        if (balance.compareTo(amount) < 0) {
            throw new InsuffientFundsException(
                    "insufficient balance!");
        }

        balance = balance.subtract(amount);
        System.out.println("Withdrwal successfull");

    }

    public void transferMoney(account Reciver, BigDecimal amount) throws InsuffientFundsException {
        this.withdraw(amount);
        Reciver.deposit(amount);
        System.out.println("Transfer successfully");

    }

    public void display() {
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Account Type: " + getAccountType());
        System.out.println("Balance: " + balance);
    }

    // abstract method
    public abstract String getAccountType();

}

// saving account
class Savingaccount extends account {
    public Savingaccount(String acountNumber, BigDecimal balance) {
        super(acountNumber, balance);

    }

    @Override
    public String getAccountType() {
        return "Saving account";
    }
}

// Current Account
class CurrentAccount extends account {

    public CurrentAccount(String accountNumber, BigDecimal balance) {
        super(accountNumber, balance);
    }

    @Override
    public String getAccountType() {
        return "Current Account";
    }
}

public class Main {
    public static void main(String[] args) {
        // creating acount
        Savingaccount savings = new Savingaccount("S101", new BigDecimal("5000.00"));

        CurrentAccount current = new CurrentAccount("C101", new BigDecimal("3000.00"));

        try {
            // Deposit
            savings.deposit(new BigDecimal("1000.00"));

            // Withdraw
            savings.withdraw(new BigDecimal("500.00"));

            // Transfer
            savings.transferMoney(current, new BigDecimal("2000.00"));
        } catch (InsuffientFundsException e) {
            System.out.println("Bank Error: " + e.getMessage());
        } catch (InvalidAmountException e) {
            System.out.println("Invalid Amount: " + e.getMessage());
        }

        // Display final balances
        System.out.println("\n--- Final Account Details ---");

        savings.display();

        System.out.println();

        current.display();
    }

}

package dev.lakshman.hackerrank;



/**
 * Abstract bank account class.<br>
 * <br>
 * <p>
 * Private Variables:<br>
 * {@link #accountHolder}: AccountHolder<br>
 * {@link #accountNumber}: Long<br>
 * {@link #pin}: int<br>
 * {@link #balance}: double
 */
public abstract class Account {
    private AccountHolder accountHolder;
    private Long accountNumber;
    private int pin;
    private double balance;

    protected Account(AccountHolder accountHolder, Long accountNumber, int pin, double startingDeposit) {
        this.accountHolder = accountHolder;
        this.accountNumber = accountNumber;
        this.pin = pin;
        this.balance = startingDeposit;
    }

    public AccountHolder getAccountHolder() {
        return this.accountHolder;
    }

    public boolean validatePin(int attemptedPin) {
        return this.pin == attemptedPin;
    }

    public synchronized double getBalance() {
        // complete the function
        return this.balance;
    }

    public Long getAccountNumber() {
        // complete the function
        return this.accountNumber;
    }

    public synchronized void creditAccount(double amount) {
        if(amount > 0){
            this.balance += amount;
        }
    }

    public synchronized boolean debitAccount(double amount) {
        if (amount == 0) {
            return true;
        }
        if (amount > 0 && this.balance >= amount) {
            this.balance -= amount;
            return true;
        }
        return false;
    }
}


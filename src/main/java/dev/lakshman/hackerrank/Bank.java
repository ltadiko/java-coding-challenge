package dev.lakshman.hackerrank;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Private Variables:<br>
 * {@link #accounts}: List&lt;Long, Account&gt;
 */
public class Bank implements BankInterface {
    private Map<Long, Account> accounts;
    private final AtomicLong newAccountNumber = new AtomicLong(1L);

    public Bank() {
        // initialize the accounts
        this.accounts = new ConcurrentHashMap<>();
    }

    public Account getAccount(Long accountNumber) {
        // complete the function
        return this.accounts.get(accountNumber);
    }

    public Long openCommercialAccount(Company company, int pin, double startingDeposit) {
        long newCommercialAccountNumber = this.newAccountNumber.getAndIncrement();
        CommercialAccount commercialAccount = new CommercialAccount(company, newCommercialAccountNumber, pin, startingDeposit);
        this.accounts.put(newCommercialAccountNumber, commercialAccount);
        return newCommercialAccountNumber;
    }

    public Long openConsumerAccount(Person person, int pin, double startingDeposit) {
        long newConsumerAccountNumber = this.newAccountNumber.getAndIncrement();
        ConsumerAccount consumerAccount = new ConsumerAccount(person, newConsumerAccountNumber, pin, startingDeposit);
        this.accounts.put(newConsumerAccountNumber, consumerAccount);
        return newConsumerAccountNumber;
    }

    public boolean authenticateUser(Long accountNumber, int pin) {
        Account account = this.accounts.get(accountNumber);
        return account != null && account.validatePin(pin);
    }

    public double getBalance(Long accountNumber) {
        Account account = this.accounts.get(accountNumber);
        return account.getBalance();
    }

    public void credit(Long accountNumber, double amount) {
        Account account = this.accounts.get(accountNumber);
        account.creditAccount(amount);
    }

    public boolean debit(Long accountNumber, double amount) {
        Account account = this.accounts.get(accountNumber);
        return account.debitAccount(amount);
    }

}

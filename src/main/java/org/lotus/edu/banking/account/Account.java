package org.lotus.edu.banking.account;

import java.math.BigDecimal;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

import static com.google.common.base.Preconditions.checkArgument;
import static java.math.BigDecimal.ZERO;

/**
 * Represents a bank account.
 */
public abstract class Account {
    private final AccountHolder accountHolder;
    private final Long accountNumber;
    private final int pin;

    private BigDecimal balance;

    private final Lock lock;

    public Account(AccountHolder accountHolder, int pin, Long accountNumber, BigDecimal initialDeposit) {
        checkArgument(accountHolder != null, "accountHolder should not be null");
        checkArgument(accountNumber != null, "accountNumber should not be null");
        checkArgument(initialDeposit != null && initialDeposit.compareTo(ZERO) >= 0,
                "initialDeposit should not be null and should be greater than zero");

        this.accountHolder = accountHolder;
        this.pin = pin;
        this.accountNumber = accountNumber;
        this.balance = initialDeposit;

        this.lock = new ReentrantLock();
    }

    public AccountHolder getAccountHolder() {
        return accountHolder;
    }

    public Long getAccountNumber() {
        return accountNumber;
    }

    public BigDecimal getBalance() {
        this.lock.lock();
        try {
            return balance;
        } finally {
            this.lock.unlock();
        }
    }

    public boolean isUserAuthenticated(int providedPin) {
        return this.pin == providedPin;
    }

    public void credit(BigDecimal amount) {
        checkArgument(amount != null && amount.compareTo(ZERO) >= 0,
                "amount should not be null and should be greater than or equal to zero");

        this.lock.lock();
        try {
            balance = balance.add(amount);
        } finally {
            this.lock.unlock();
        }
    }

    public boolean debit(BigDecimal amount) {
        checkArgument(amount != null && amount.compareTo(ZERO) >= 0,
                "amount should not be null and should be greater than or equal to zero");

        this.lock.lock();
        try {
            if (balance.compareTo(amount) >= 0) {
                balance = balance.subtract(amount);
                return true;
            }
            return false;
        } finally {
            this.lock.unlock();
        }
    }
}

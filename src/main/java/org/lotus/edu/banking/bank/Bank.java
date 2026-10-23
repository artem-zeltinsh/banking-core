package org.lotus.edu.banking.bank;

import org.lotus.edu.banking.account.Account;
import org.lotus.edu.banking.account.CommercialAccount;
import org.lotus.edu.banking.account.ConsumerAccount;
import org.lotus.edu.banking.customer.Company;
import org.lotus.edu.banking.customer.Person;
import org.lotus.edu.banking.transaction.TransactionResult;

import java.math.BigDecimal;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.atomic.AtomicLong;
import java.util.function.Function;

import static com.google.common.base.Preconditions.checkArgument;
import static org.lotus.edu.banking.transaction.TransactionResult.*;

/**
 * Represents a bank, which manages accounts for commercial and consumer entities.
 */
public class Bank {
    private final ConcurrentMap<Long, Account> accounts;
    private final AtomicLong seqNumber;

    public Bank() {
        this.accounts = new ConcurrentHashMap<>();
        this.seqNumber = new AtomicLong(1000L);
    }

    public CommercialAccount createCommercialAccount(Company company, int pin, BigDecimal initialDeposit) {
        checkArgument(company != null, "company should not be null");
        checkArgument(initialDeposit != null && initialDeposit.compareTo(BigDecimal.ZERO) >= 0,
                "Initial deposit should not be null and should be greater than or equal to zero");

        CommercialAccount commercialAccount = new CommercialAccount(company, pin, seqNumber.incrementAndGet(), initialDeposit);
        accounts.put(commercialAccount.getAccountNumber(), commercialAccount);
        return commercialAccount;
    }

    public ConsumerAccount createConsumerAccount(Person person, int pin, BigDecimal initialDeposit) {
        checkArgument(person != null, "person should not be null");
        checkArgument(initialDeposit != null && initialDeposit.compareTo(BigDecimal.ZERO) >= 0,
                "Initial deposit should not be null and should be greater than or equal to zero");

        ConsumerAccount consumerAccount = new ConsumerAccount(person, pin, seqNumber.incrementAndGet(), initialDeposit);
        accounts.put(consumerAccount.getAccountNumber(), consumerAccount);
        return consumerAccount;
    }

    public boolean verifyPin(Long accountNumber, int providedPin) {
        checkArgument(accountNumber != null, "accountNumber should not be null");

        Account account = accounts.get(accountNumber);
        if (account != null) {
            return account.isUserAuthenticated(providedPin);
        }
        return false;
    }

    public TransactionResult credit(Long accountNumber, int pin, BigDecimal amount) {
        return execute(accountNumber, pin, amount, a -> {
            a.credit(amount);
            return true;
        });
    }

    public TransactionResult debit(Long accountNumber, int pin, BigDecimal amount) {
        return execute(accountNumber, pin, amount,
                account -> account.debit(amount));
    }

    private TransactionResult execute(
            Long accountNumber,
            int pin,
            BigDecimal amount,
            Function<Account, Boolean> operation
    ) {
        checkArgument(accountNumber != null, "accountNumber should not be null");
        checkArgument(
                amount != null && amount.compareTo(BigDecimal.ZERO) >= 0,
                "amount should not be null and should be greater than or equal to zero"
        );

        Account account = accounts.get(accountNumber);
        if (account == null) {
            return ACCOUNT_NOT_FOUND;
        }
        if (!account.isUserAuthenticated(pin)) {
            return INVALID_PIN;
        }

        return operation.apply(account) ? SUCCESS : INSUFFICIENT_FUNDS;
    }
}

package org.lotus.edu.banking.bank;

import org.junit.jupiter.api.Test;
import org.lotus.edu.banking.account.Account;
import org.lotus.edu.banking.customer.Company;
import org.lotus.edu.banking.customer.Person;
import org.lotus.edu.banking.transaction.TransactionResult;

import java.math.BigDecimal;

import static java.math.BigDecimal.TEN;
import static org.junit.jupiter.api.Assertions.*;
import static org.lotus.edu.banking.transaction.TransactionResult.*;

public class BankTest {

    @Test
    public void whenAnAccountIsCreated_ThenTheAccountNumberShouldBeSequential() {
        Bank bank = new Bank();

        Person jane = new Person("Jane", "Miller", "123456789");
        Account janeAccount = bank.createConsumerAccount(jane, 3535, BigDecimal.valueOf(50.50));

        Person mary = new Person("Mary", "Smith", "987654321");
        Account maryAccount = bank.createConsumerAccount(mary, 3636, BigDecimal.valueOf(23.23));
        assertEquals(janeAccount.getAccountNumber() + 1, maryAccount.getAccountNumber());

        Person john = new Person("John", "Doe", "912219921");
        Account johnAccount = bank.createConsumerAccount(john, 1111, BigDecimal.valueOf(11.11));
        assertEquals(maryAccount.getAccountNumber() + 1, johnAccount.getAccountNumber());

        Company lotus = new Company("2456741");
        Account lotusAccount = bank.createCommercialAccount(lotus, 1234, BigDecimal.valueOf(250_000.00));
        assertEquals(johnAccount.getAccountNumber() + 1, lotusAccount.getAccountNumber());
    }

    @Test
    public void whenACorrectPinIsEntered_ThenTheUserIsAuthenticated() {
        Bank bank = new Bank();

        Person mary = new Person("Mary", "Smith", "987654321");
        Account maryAccount = bank.createConsumerAccount(mary, 3636, BigDecimal.valueOf(23.23));

        assertFalse(bank.verifyPin(maryAccount.getAccountNumber(), 1111));
        assertTrue(bank.verifyPin(maryAccount.getAccountNumber(), 3636));
    }

    @Test
    void whenCreditAndDebitWithUnknownAccount_ThenReturnAccountNotFound() {
        Bank bank = new Bank();

        assertEquals(ACCOUNT_NOT_FOUND, bank.credit(2001L, 3636, TEN));
        assertEquals(ACCOUNT_NOT_FOUND, bank.debit(2001L, 3636, TEN));
    }

    @Test
    void whenDebitBeyondBalance_ThenReturnsInsufficientFundsWithoutChangingBalance() {
        Bank bank = new Bank();

        Person mary = new Person("Mary", "Smith", "987654321");
        Account account = bank.createConsumerAccount(mary, 3636, new BigDecimal("23.23"));

        TransactionResult result =
                bank.debit(account.getAccountNumber(), 3636, new BigDecimal("23.24"));

        assertEquals(INSUFFICIENT_FUNDS, result);
        assertEquals(new BigDecimal("23.23"), account.getBalance());
    }

    @Test
    void whenCreditAndDebitWithWrongPin_ThenReturnInvalidPinAndLeaveBalanceUnchanged() {
        Bank bank = new Bank();
        Person mary = new Person("Mary", "Smith", "987654321");
        Account account = bank.createConsumerAccount(
                mary, 3636, new BigDecimal("23.23"));

        assertEquals(INVALID_PIN, bank.credit(account.getAccountNumber(), 1111, TEN));
        assertEquals(INVALID_PIN, bank.debit(account.getAccountNumber(), 1111, TEN));

        assertEquals(new BigDecimal("23.23"), account.getBalance());
    }

    @Test
    void whenCreditWithValidPin_ThenUpdatesBalanceAndReturnsSuccess() {
        Bank bank = new Bank();

        Person mary = new Person("Mary", "Smith", "987654321");
        Account account = bank.createConsumerAccount(mary, 3636, new BigDecimal("23.23"));

        TransactionResult result = bank.credit(account.getAccountNumber(), 3636, TEN);

        assertEquals(SUCCESS, result);
        assertEquals(new BigDecimal("33.23"), account.getBalance());
    }

    @Test
    void whenDebitWithValidPin_ThenUpdatesBalanceAndReturnsSuccess() {
        Bank bank = new Bank();

        Person mary = new Person("Mary", "Smith", "987654321");
        Account account = bank.createConsumerAccount(mary, 3636, new BigDecimal("23.23"));

        TransactionResult result = bank.debit(account.getAccountNumber(), 3636, new BigDecimal("3.23"));

        assertEquals(SUCCESS, result);
        assertEquals(new BigDecimal("20.00"), account.getBalance());
    }
}

package org.lotus.edu.banking.transaction;

/**
 * Indicates the outcome of a bank account transaction.
 *
 * Used to report whether a credit or debit operation completed successfully
 * or failed because the account could not be found, the provided PIN was
 * invalid, or the account had insufficient funds for the requested debit.
 */
public enum TransactionResult {
    SUCCESS,
    INSUFFICIENT_FUNDS,
    ACCOUNT_NOT_FOUND,
    INVALID_PIN
}

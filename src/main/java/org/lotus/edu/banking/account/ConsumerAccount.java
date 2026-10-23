package org.lotus.edu.banking.account;

import org.lotus.edu.banking.customer.Person;

import java.math.BigDecimal;

public class ConsumerAccount extends Account {
    public ConsumerAccount(Person person, int pin, long accountNumber, BigDecimal deposit) {
        super(person, pin, accountNumber, deposit);
    }
}

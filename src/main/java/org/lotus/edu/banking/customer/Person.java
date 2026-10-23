package org.lotus.edu.banking.customer;

import org.lotus.edu.banking.account.AccountHolder;

public class Person extends AccountHolder {
    private final String firstName;
    private final String lastName;

    public Person(String firstName, String lastName, String taxId) {
        super(taxId);
        this.firstName = firstName;
        this.lastName = lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }
}

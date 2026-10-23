package org.lotus.edu.banking.account;

import org.lotus.edu.banking.customer.Company;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CommercialAccount extends Account {

    private final List<String> authorizedUsers;

    public CommercialAccount(Company accountHolder, int pin, Long accountNumber, BigDecimal deposit) {
        super(accountHolder, pin, accountNumber, deposit);
        this.authorizedUsers = new CopyOnWriteArrayList<>();
    }

    public List<String> getAuthorizedUsers() {
        return Collections.unmodifiableList(authorizedUsers);
    }

    public boolean addAuthorizedUser(String user) {
        return authorizedUsers.add(user);
    }
}

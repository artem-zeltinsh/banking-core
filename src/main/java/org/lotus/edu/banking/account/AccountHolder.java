package org.lotus.edu.banking.account;

public abstract class AccountHolder {
    private final String id;

    public AccountHolder(String id) {
        this.id = id;
    }

    public String getId() {
        return id;
    }
}

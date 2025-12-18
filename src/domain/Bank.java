package domain;

import java.util.UUID;

public class Bank {
    private final UUID id;
    private String name;

    public Bank(String name) {
        this.id = UUID.randomUUID();
        this.name = name;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }
}


package co.com.bancolombia.model.auth.model;

import co.com.bancolombia.model.auth.value.Email;
import co.com.bancolombia.model.auth.value.Name;
import co.com.bancolombia.model.auth.value.Password;

import java.util.UUID;

public final class User {
    private final UUID id;
    private final Email email;
    private final Password password;
    private final Name name;

    public User(UUID id, Email email, Password password, Name name) {
        this.id = id;
        this.email = email;
        this.password = password;
        this.name = name;
    }

    public UUID id() {
        return id;
    }

    public Email email() {
        return email;
    }

    public Password password() {
        return password;
    }

    public Name name() {
        return name;
    }
}

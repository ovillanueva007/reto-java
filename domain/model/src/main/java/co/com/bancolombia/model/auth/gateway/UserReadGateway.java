
package co.com.bancolombia.model.auth.gateway;

import co.com.bancolombia.model.auth.model.User;

import java.util.Optional;

public interface UserReadGateway {
    Optional<User> findByEmail(String email);
}

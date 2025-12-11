
package co.com.bancolombia.auth.user;

import co.com.bancolombia.model.auth.gateway.UserReadGateway;
import co.com.bancolombia.model.auth.gateway.UserWriteGateway;
import co.com.bancolombia.model.auth.model.User;
import org.springframework.stereotype.Component;


import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Component
public final class RedisUserAdapter implements UserReadGateway, UserWriteGateway {

    private final Map<String, User> mapUsers = new ConcurrentHashMap<>();

    @Override
    public Optional<User> findByEmail(String email) {

        return Optional.ofNullable(mapUsers.get(email));
    }

    @Override
    public void save(User user) {

        mapUsers.put(user.email().value(), user);
    }
}

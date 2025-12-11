
package co.com.bancolombia.auth.session;

import co.com.bancolombia.model.session.gateway.SessionReadGateway;
import co.com.bancolombia.model.session.gateway.SessionWriteGateway;
import co.com.bancolombia.model.session.model.Session;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;


@Component
public final class RedisSessionAdapter implements SessionReadGateway, SessionWriteGateway {
    private final Map<UUID, Session> mapSessions = new HashMap<>();

    @Override
    public Optional<Session> findById(UUID id) {

        return Optional.ofNullable(mapSessions.get(id));
    }

    @Override
    public void save(Session session) {

        mapSessions.put(session.sessionId(), session);
    }
}

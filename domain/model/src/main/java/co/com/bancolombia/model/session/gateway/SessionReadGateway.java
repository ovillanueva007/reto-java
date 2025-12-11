
package co.com.bancolombia.model.session.gateway;

import co.com.bancolombia.model.session.model.Session;

import java.util.Optional;
import java.util.UUID;

public interface SessionReadGateway {
    Optional<Session> findById(UUID sessionId);
}

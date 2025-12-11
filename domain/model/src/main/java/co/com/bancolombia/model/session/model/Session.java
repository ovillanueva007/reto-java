package co.com.bancolombia.model.session.model;

import java.time.Instant;
import java.util.UUID;

public final class Session {
    private final UUID sessionId;
    private final UUID userId;
    private final Instant createdAt;

    public Session(UUID sessionId, UUID userId, Instant createdAt) {
        this.sessionId = sessionId;
        this.userId = userId;
        this.createdAt = createdAt;
    }

    public UUID sessionId() {
        return sessionId;
    }

    public UUID userId() {
        return userId;
    }

    public Instant createdAt() {
        return createdAt;
    }
}

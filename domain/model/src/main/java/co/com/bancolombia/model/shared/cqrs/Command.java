
package co.com.bancolombia.model.shared.cqrs;

public final class Command<T> {
    private final T payload;
    private final ContextData context;

    public Command(T payload, ContextData context) {
        this.payload = payload;
        this.context = context;
    }

    public T payload() {
        return payload;
    }

    public ContextData context() {
        return context;
    }
}


package co.com.bancolombia.model.shared.cqrs;

public final class ContextData {
    private final String messageId;
    private final String xRequestId;

    public ContextData(String messageId, String xRequestId) {
        this.messageId = messageId;
        this.xRequestId = xRequestId;
    }

    public String messageId() {

        return messageId;
    }

    public String xRequestId() {

        return xRequestId;
    }
}

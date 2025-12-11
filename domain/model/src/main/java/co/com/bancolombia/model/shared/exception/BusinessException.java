
package co.com.bancolombia.model.shared.exception;

public class BusinessException extends BusinessExceptionECS {
    public BusinessException(ConstantBusinessException constant, String internalMessage) {
        super(constant, internalMessage);
    }
}

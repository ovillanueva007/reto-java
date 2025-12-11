
package co.com.bancolombia.model.shared.exception;

public class BusinessExceptionECS extends RuntimeException {
    private final ConstantBusinessException constant;

    public BusinessExceptionECS(ConstantBusinessException constant, String internalMessage) {
        super(internalMessage);
        this.constant = constant;
    }

    public ConstantBusinessException getConstant() {
        return constant;
    }
}

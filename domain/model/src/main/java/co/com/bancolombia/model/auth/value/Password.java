
package co.com.bancolombia.model.auth.value;

import co.com.bancolombia.model.shared.exception.BusinessException;
import co.com.bancolombia.model.shared.exception.ConstantBusinessException;

public final class Password {
    private final String value;

    public Password(String value) {
        if (value == null || value.length() < 8) {
            throw new BusinessException(ConstantBusinessException.WEAK_PASSWORD, "Too short");
        }
        this.value = value;
    }

    public String value() {
        return value;
    }
}

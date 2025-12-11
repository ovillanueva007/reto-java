
package co.com.bancolombia.model.auth.value;

import co.com.bancolombia.model.shared.exception.BusinessException;
import co.com.bancolombia.model.shared.exception.ConstantBusinessException;

public final class Name {
    private final String value;

    public Name(String value) {
        if (value == null || value.isEmpty()) {
            throw new BusinessException(ConstantBusinessException.WEAK_PASSWORD, "Empty");
        }
        this.value = value;
    }

    public String value() {
        return value;
    }
}

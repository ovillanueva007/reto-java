
package co.com.bancolombia.model.auth.value;

import co.com.bancolombia.model.shared.exception.BusinessException;
import co.com.bancolombia.model.shared.exception.ConstantBusinessException;

import java.util.regex.Pattern;

public final class Email {
    private static final Pattern REGEX = Pattern.compile("^[A-Za-z0-9._%+-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    private final String value;

    public Email(String value) {
        if (value == null || !REGEX.matcher(value).matches()) {
            throw new BusinessException(ConstantBusinessException.INVALID_EMAIL_FORMAT, "Bad email: " + value);
        }
        this.value = value;
    }

    public String value() {
        return value;
    }
}

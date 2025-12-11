
package co.com.bancolombia.model.shared.exception;

public enum ConstantBusinessException {
    INVALID_EMAIL_FORMAT(400, "INVALID_EMAIL_FORMAT", "Email format is not valid"),
    WEAK_PASSWORD(400, "WEAK_PASSWORD", "Password must have at least 8 characters"),
    MALFORMED_REQUEST(400, "MALFORMED_REQUEST", "Malformed request"),
    INVALID_CREDENTIALS(401, "INVALID_CREDENTIALS", "Invalid credentials"),
    USER_NOT_FOUND(404, "USER_NOT_FOUND", "User not found"),
    EMAIL_ALREADY_EXISTS(409, "EMAIL_ALREADY_EXISTS", "Email already exists"),
    UNEXPECTED_ERROR(500, "UNEXPECTED_ERROR", "Unexpected error");

    public final int httpStatus;
    public final String errorCode;
    public final String message;

    ConstantBusinessException(int httpStatus, String errorCode, String message) {
        this.httpStatus = httpStatus;
        this.errorCode = errorCode;
        this.message = message;
    }
}

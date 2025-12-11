
package co.com.bancolombia.usecase.signin;

import co.com.bancolombia.model.auth.gateway.UserReadGateway;
import co.com.bancolombia.model.auth.value.Email;
import co.com.bancolombia.model.session.gateway.SessionWriteGateway;
import co.com.bancolombia.model.session.model.Session;
import co.com.bancolombia.model.shared.cqrs.Query;
import co.com.bancolombia.model.shared.exception.BusinessException;
import co.com.bancolombia.model.shared.exception.ConstantBusinessException;

import java.time.Instant;
import java.util.UUID;

public final class SignInUseCase {
    private final UserReadGateway userRead;
    private final SessionWriteGateway sessionWrite;

    public SignInUseCase(UserReadGateway userRead, SessionWriteGateway sessionWrite) {
        this.userRead = userRead;
        this.sessionWrite = sessionWrite;
    }

    public SignInResult execute(Query<SignInQueryData> qry) {
        var email = new Email(qry.payload().email());
        var user = userRead.findByEmail(email.value())
                .orElseThrow(() -> new BusinessException(ConstantBusinessException.USER_NOT_FOUND, "Usuario no encontrado"));

        if (!user.password().value().equals(qry.payload().password())) {
            throw new BusinessException(ConstantBusinessException.INVALID_CREDENTIALS, "Password invalido");
        }

        var sessionId = UUID.randomUUID();
        sessionWrite.save(new Session(sessionId, user.id(), Instant.now()));
        return new SignInResult(sessionId);
    }
}

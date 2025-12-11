
package co.com.bancolombia.usecase.signup;

import co.com.bancolombia.model.auth.gateway.UserReadGateway;
import co.com.bancolombia.model.auth.gateway.UserWriteGateway;
import co.com.bancolombia.model.auth.model.User;
import co.com.bancolombia.model.auth.value.Email;
import co.com.bancolombia.model.auth.value.Name;
import co.com.bancolombia.model.auth.value.Password;
import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.exception.BusinessException;
import co.com.bancolombia.model.shared.exception.ConstantBusinessException;

import java.util.UUID;

public final class SignUpUseCase {
    private final UserReadGateway userRead;
    private final UserWriteGateway userWrite;

    public SignUpUseCase(UserReadGateway userRead, UserWriteGateway userWrite) {
        this.userRead = userRead;
        this.userWrite = userWrite;
    }

    public void execute(Command<SignUpCommandData> cmd) {
        var email = new Email(cmd.payload().email());
        var password = new Password(cmd.payload().password());
        var name = new Name(cmd.payload().name());

        userRead.findByEmail(email.value()).ifPresent(u -> {
            throw new BusinessException(ConstantBusinessException.EMAIL_ALREADY_EXISTS, "Email ya existe");
        });

        var user = new User(UUID.randomUUID(), email, password, name);
        userWrite.save(user);
    }
}

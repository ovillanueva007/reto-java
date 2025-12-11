
package co.com.bancolombia.usecase.signup;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

class SignUpUseCaseTest {

}

/*   @Test
    void signup_ok() {
        var adapter = new RedisUserAdapter();
        var useCase = new SignUpUseCase(adapter, adapter);
        var ctx = new ContextData("102030", "102030");
        assertDoesNotThrow(() -> useCase.execute(new Command<>(new SignUpCommandData("omar@aaa.com", "12345678", "Omar"), ctx)));
    }

    @Test
    void signup_duplicated_email() {
        var adapter = new RedisUserAdapter();
        var useCase = new SignUpUseCase(adapter, adapter);
        var ctx = new ContextData("102030", "908070");
        useCase.execute(new Command<>(new SignUpCommandData("omar@aaa.com", "12345678", "Omar"), ctx));
        assertThrows(BusinessException.class, () -> useCase.execute(new Command<>(new SignUpCommandData("omar@aaa.com", "11223344", "Omar"), ctx)));
    }

    @Test
    void signup_invalid_email() {
        var adapter = new RedisUserAdapter();
        var useCase = new SignUpUseCase(adapter, adapter);
        var ctx = new ContextData("102030", "908070");
        assertThrows(BusinessException.class, () -> useCase.execute(new Command<>(new SignUpCommandData("omar.com", "12345678", "Omar"), ctx)));
    }

    @Test
    void signup_weak_password() {
        var adapter = new RedisUserAdapter();
        var useCase = new SignUpUseCase(adapter, adapter);
        var ctx = new ContextData("102030", "908070");
        assertThrows(BusinessException.class, () -> useCase.execute(new Command<>(new SignUpCommandData("omar@aaa.com", "1234", "Omar"), ctx)));
    }*/



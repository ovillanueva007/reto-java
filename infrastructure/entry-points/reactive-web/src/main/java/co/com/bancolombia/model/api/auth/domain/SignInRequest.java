package co.com.bancolombia.model.api.auth.domain;

import jakarta.validation.constraints.NotBlank;

/*@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SignInRequest {

    private String email;
    private String password;
}*/
public record SignInRequest(
        @NotBlank String email,
        @NotBlank String password
) {
}

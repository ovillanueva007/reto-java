package co.com.bancolombia.model.api.auth.domain;

import jakarta.validation.constraints.NotBlank;

/*@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SignUpRequest {

    private String email;
    private String password;
    private String name;
}*/
public record SignUpRequest(
        @NotBlank String email,
        @NotBlank String password,
        @NotBlank String name
) {
}

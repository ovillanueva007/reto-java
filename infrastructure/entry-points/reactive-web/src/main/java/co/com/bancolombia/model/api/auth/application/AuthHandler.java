package co.com.bancolombia.model.api.auth.application;

import co.com.bancolombia.model.api.auth.domain.SignInRequest;
import co.com.bancolombia.model.api.auth.domain.SignUpRequest;
import co.com.bancolombia.model.shared.cqrs.Command;
import co.com.bancolombia.model.shared.cqrs.ContextData;
import co.com.bancolombia.model.shared.cqrs.Query;
import co.com.bancolombia.usecase.signin.SignInQueryData;
import co.com.bancolombia.usecase.signin.SignInUseCase;
import co.com.bancolombia.usecase.signup.SignUpCommandData;
import co.com.bancolombia.usecase.signup.SignUpUseCase;
import lombok.RequiredArgsConstructor;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.server.ServerRequest;
import org.springframework.web.reactive.function.server.ServerResponse;
import reactor.core.publisher.Mono;

@Component
@RequiredArgsConstructor
public class AuthHandler {
    private final SignUpUseCase signUpUseCase;
    private final SignInUseCase signInUseCase;

//    public Mono<ServerResponse> signUp(ServerRequest request){
//        return request.bodyToMono(SignUpRequest.class)
//                .flatMap(body -> ServerResponse.status(HttpStatus.OK).bodyValue(body.getName()));
//    }

    public Mono<ServerResponse> signUp(ServerRequest request) {
        return request.bodyToMono(SignUpRequest.class)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("MALFORMED")))
                .flatMap(body -> {
                    var ctx = getContextData(request);
                    signUpUseCase.execute(new Command<>(new SignUpCommandData(body.email(), body.password(), body.name()), ctx));
                    return ServerResponse.status(201)
                            .contentType(MediaType.APPLICATION_JSON)
                            .headers(h -> h.add("x-request-id", ctx.xRequestId()))
                            .build();
                });
    }

    public Mono<ServerResponse> signIn(ServerRequest request) {
        return request.bodyToMono(SignInRequest.class)
                .switchIfEmpty(Mono.error(new IllegalArgumentException("MALFORMED")))
                .flatMap(body -> {
                    var contextData = getContextData(request);
                    var result = signInUseCase.execute(new Query<>(new SignInQueryData(body.email(), body.password()), contextData));
                    return ServerResponse.ok()
                            .headers(h -> h.add("x-request-id", contextData.xRequestId()))
                            .contentType(MediaType.APPLICATION_JSON)
                            .bodyValue(new java.util.HashMap<String, Object>() {{
                                put("session_id", result.sessionId().toString());
                            }});
                });
    }

    private ContextData getContextData(ServerRequest request) {
        var headers = request.headers();
        var messageId = headers.firstHeader("message-id");
        var xRequestId = headers.firstHeader("x-request-id");
        return new ContextData(messageId, xRequestId);
    }
}

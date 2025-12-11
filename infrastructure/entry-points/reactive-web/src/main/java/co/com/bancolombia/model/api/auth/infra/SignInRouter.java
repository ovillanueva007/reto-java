package co.com.bancolombia.model.api.auth.infra;

import co.com.bancolombia.model.api.auth.application.AuthHandler;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.server.RequestPredicates;
import org.springframework.web.reactive.function.server.RouterFunction;
import org.springframework.web.reactive.function.server.RouterFunctions;
import org.springframework.web.reactive.function.server.ServerResponse;


import static org.springframework.web.reactive.function.server.RequestPredicates.POST;
import static org.springframework.web.reactive.function.server.RouterFunctions.route;

@Configuration
public class SignInRouter {

    @Bean
    public RouterFunction<ServerResponse> signInRoute(AuthHandler handler) {
        return RouterFunctions
                .route(RequestPredicates.POST("/signup"), handler::signUp)
                .andRoute(RequestPredicates.POST("/signin"), handler::signIn);
    }
}

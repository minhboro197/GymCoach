package org.example.Controller;

import lombok.RequiredArgsConstructor;
import org.example.Config.CustomReactiveAuthorizationRequestResolver;
import org.example.DTO.LoginRequestDTO;
import org.example.Grpc.UserClientService;
import org.example.Service.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.core.endpoint.OAuth2AuthorizationRequest;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;
import user.CheckUserGrpc;
import user.UserEmailPassWordResponseGrpc;

import java.util.Map;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final ReactiveClientRegistrationRepository clientRegistrationRepository;
    private final UserClientService userClientService;
    private final JwtService jwtService;


    @GetMapping("/google-url")
    public Mono<Map<String, String>> getGoogleLoginUrl(ServerWebExchange exchange) {

        var resolver = new CustomReactiveAuthorizationRequestResolver(
                this.clientRegistrationRepository
        );

        Mono<OAuth2AuthorizationRequest> authRequestMono =
                resolver.resolve(exchange, "google");

        // Get the URL and return it in a JSON map
        return authRequestMono
                .map(OAuth2AuthorizationRequest::getAuthorizationRequestUri)
                .map(uri -> Map.of("url", uri));
    }

    @GetMapping("/generate-token")
    public String getMyInfo(@AuthenticationPrincipal OAuth2User oauth2User) { // session cookies

        // The 'oauth2User' object is populated with the data

        if (oauth2User != null) {
            String email = oauth2User.getAttribute("email");
            CheckUserGrpc user = userClientService.checkUser(email);
            if(user.getResult().equals("error")){
                return "Error";
            }
            return jwtService.generateToken(oauth2User.getAttribute("email"),user.getRole());
        }
        return "User not authenticated";
    }

    @PostMapping("/signin")
    public ResponseEntity<String> signIn(@RequestBody LoginRequestDTO loginRequestDTO){
        UserEmailPassWordResponseGrpc user = userClientService.checkLogin(loginRequestDTO.getEmail(), loginRequestDTO.getPassword());
        if (user.getResult().equals("true")){
            return ResponseEntity.ok(jwtService.generateToken(loginRequestDTO.getEmail(),user.getRole()));
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Login failed");
    }
}

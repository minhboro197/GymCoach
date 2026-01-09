package org.example.Config;

import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.client.registration.ClientRegistration;
import org.springframework.security.oauth2.client.registration.ReactiveClientRegistrationRepository;
import org.springframework.security.oauth2.client.web.server.ServerOAuth2AuthorizationRequestResolver;
import org.springframework.security.oauth2.core.endpoint.OAuth2AuthorizationRequest;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

@RequiredArgsConstructor
public class CustomReactiveAuthorizationRequestResolver implements ServerOAuth2AuthorizationRequestResolver {
    private final ReactiveClientRegistrationRepository clientRegistrationRepository;

    @Override
    public Mono<OAuth2AuthorizationRequest> resolve(ServerWebExchange exchange){
        return Mono.empty();
    }

    @Override
    public Mono<OAuth2AuthorizationRequest> resolve(ServerWebExchange exchange, String clientRegistrationId){
        return clientRegistrationRepository.findByRegistrationId(clientRegistrationId)
                .map(this::createAuthorizationRequest);
    }

    private OAuth2AuthorizationRequest createAuthorizationRequest(ClientRegistration reg){
        OAuth2AuthorizationRequest.Builder builder = OAuth2AuthorizationRequest.authorizationCode()
                .authorizationUri(reg.getProviderDetails().getAuthorizationUri())
                .clientId(reg.getClientId())
                .redirectUri(reg.getRedirectUri())
                .scopes(reg.getScopes())
                .state("xyz123") // generate dynamic state in real scenario
                .additionalParameters(params -> {
                    // you can add PKCE here if needed
                });

        return builder.build();
    }
}

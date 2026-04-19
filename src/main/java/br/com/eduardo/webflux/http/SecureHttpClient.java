package br.com.eduardo.webflux.http;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.ObjectMapper;

@Component
public final class SecureHttpClient extends BaseHttpClient {
    public SecureHttpClient(
            @Qualifier("webClientBuilderWithCert") WebClient.Builder builder,
            ObjectMapper objectMapper
    ) {
        super(builder, objectMapper);
    }
}
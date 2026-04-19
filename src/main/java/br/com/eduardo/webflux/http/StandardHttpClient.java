package br.com.eduardo.webflux.http;

import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;
import tools.jackson.databind.ObjectMapper;

@Primary
@Component
public final class StandardHttpClient extends BaseHttpClient {
    public StandardHttpClient(
            @Qualifier("webClientBuilderWithoutCert") WebClient.Builder builder,
            ObjectMapper objectMapper
    ) {
        super(builder, objectMapper);
    }
}
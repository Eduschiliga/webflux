package br.com.eduardo.webflux.http;

import br.com.eduardo.webflux.excepion.custom.ApiException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.HttpStatusCode;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;
import tools.jackson.databind.ObjectMapper;

public abstract sealed class BaseHttpClient permits StandardHttpClient, SecureHttpClient {
    private static final Logger log = LoggerFactory.getLogger(BaseHttpClient.class);
    protected final WebClient webClient;
    protected final ObjectMapper objectMapper;

    protected BaseHttpClient(WebClient.Builder builder, ObjectMapper objectMapper) {
        this.webClient = builder.build();
        this.objectMapper = objectMapper;
    }

    public <R, E> R get(String uri, Class<R> responseType, Class<E> errorType, HttpHeaders headers) {
        return execute(HttpMethod.GET, uri, null, responseType, errorType, headers);
    }

    public <R, E> R post(String uri, Object body, Class<R> responseType, Class<E> errorType, HttpHeaders headers) {
        return execute(HttpMethod.POST, uri, body, responseType, errorType, headers);
    }

    public <R, E> R put(String uri, Object body, Class<R> responseType, Class<E> errorType, HttpHeaders headers) {
        return execute(HttpMethod.PUT, uri, body, responseType, errorType, headers);
    }

    public <R, E> R patch(String uri, Object body, Class<R> responseType, Class<E> errorType, HttpHeaders headers) {
        return execute(HttpMethod.PATCH, uri, body, responseType, errorType, headers);
    }

    public <R, E> R delete(String uri, Class<R> responseType, Class<E> errorType, HttpHeaders headers) {
        return execute(HttpMethod.DELETE, uri, null, responseType, errorType, headers);
    }

    protected <R, E> R execute(HttpMethod method, String uri, Object body, Class<R> responseType, Class<E> errorType, HttpHeaders headers) {
        var request = webClient.method(method).uri(uri);

        if (headers != null && !headers.isEmpty()) {
            request.headers(h -> h.addAll(headers));
        }

        if (body != null) {
            request.bodyValue(body);
        }

        return request.retrieve()
                .onStatus(HttpStatusCode::isError, response -> response.bodyToMono(String.class)
                        .defaultIfEmpty("")
                        .flatMap(rawBody -> {
                            String errorDetails = "Erro desconhecido ou corpo vazio";
                            try {
                                if (!rawBody.isBlank()) {
                                    E parsedError = objectMapper.readValue(rawBody, errorType);
                                    if (parsedError != null) {
                                        errorDetails = parsedError.toString();
                                    }
                                }
                            } catch (Exception ex) {
                                String safeHtml = rawBody.length() > 500 ? rawBody.substring(0, 500) + "..." : rawBody;
                                return Mono.error(new ApiException(response.statusCode(), safeHtml));
                            }
                            return Mono.error(new ApiException(response.statusCode(), errorDetails));
                        })
                )
                .bodyToMono(responseType)
                .onErrorMap(ex -> {
                    if (ex instanceof ApiException) {
                        return ex;
                    }
                    log.error("[HTTP] Falha na requisição de rede [{} {}]: {}", method, uri, ex.getMessage());
                    return ex;
                })
                .block();
    }
}
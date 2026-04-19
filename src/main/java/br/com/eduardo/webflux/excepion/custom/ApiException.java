package br.com.eduardo.webflux.excepion.custom;

import org.springframework.http.HttpStatusCode;

public class ApiException extends RuntimeException {

    private final HttpStatusCode status;
    private final String error;

    public ApiException(HttpStatusCode status, String error) {
        super("HTTP Error: " + status.value() + " - " + error, null, true, false);
        this.status = status;
        this.error = error;
    }

    public HttpStatusCode getStatus() {
        return status;
    }

    public String getMessage() {
        return error;
    }
}
package br.com.eduardo.webflux.model;

import org.jspecify.annotations.NonNull;

public record RickAndMortyExceptionResponse(
        String error
) {
    @Override
    public @NonNull String toString() {
        return error;
    }
}

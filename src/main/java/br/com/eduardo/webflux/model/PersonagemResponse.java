package br.com.eduardo.webflux.model;

public record PersonagemResponse(
        Long id,
        String name,
        String status
) {
}

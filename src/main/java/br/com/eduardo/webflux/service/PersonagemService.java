package br.com.eduardo.webflux.service;

import br.com.eduardo.webflux.http.StandardHttpClient;
import br.com.eduardo.webflux.model.RickAndMortyExceptionResponse;
import br.com.eduardo.webflux.model.PersonagemResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.stereotype.Service;

@Service
public class PersonagemService {
    private static final String BASE_URL = "https://rickandmortyapi.com/api";

    private final StandardHttpClient httpClient;

    public PersonagemService(StandardHttpClient httpClient) {
        this.httpClient = httpClient;
    }

    public PersonagemResponse buscarPorId(Long personagemId) {
        return httpClient.get(
                BASE_URL + "/character/" + personagemId,
                PersonagemResponse.class,
                RickAndMortyExceptionResponse.class,
                new HttpHeaders()
        );
    }
}
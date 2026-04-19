package br.com.eduardo.webflux.controller;

import br.com.eduardo.webflux.model.PersonagemResponse;
import br.com.eduardo.webflux.service.PersonagemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("api/personagem")
public class PersonagemController {
    private final PersonagemService productService;

    public PersonagemController(PersonagemService productService) {
        this.productService = productService;
    }

    @GetMapping("/{personagemId}")
    public ResponseEntity<PersonagemResponse> buscarPorId(
            @PathVariable Long personagemId
    ) {
        return ResponseEntity.ok().body(productService.buscarPorId(personagemId));
    }
}

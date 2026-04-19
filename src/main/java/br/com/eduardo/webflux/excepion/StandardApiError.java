package br.com.eduardo.webflux.excepion;

public record StandardApiError(int status, String detail) {
}
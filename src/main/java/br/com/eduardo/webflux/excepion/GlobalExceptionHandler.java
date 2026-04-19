package br.com.eduardo.webflux.excepion;

import br.com.eduardo.webflux.excepion.custom.ApiException;
import jakarta.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    private static final Logger log = LoggerFactory.getLogger(GlobalExceptionHandler.class);

    @ExceptionHandler(ApiException.class)
    public ResponseEntity<StandardApiError> handleApiException(ApiException ex, HttpServletRequest request) {
        log.warn("[Global Handler] Falha na integração reportada na rota {}: {}", request.getRequestURI(), ex.getMessage());

        StandardApiError error = new StandardApiError(
                ex.getStatus().value(),
                ex.getMessage()
        );

        return ResponseEntity.status(ex.getStatus()).body(error);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<StandardApiError> handleGenericException(Exception ex, HttpServletRequest request) {
        log.error("[Global Handler] Erro interno não tratado na rota {}: ", request.getRequestURI(), ex);

        StandardApiError error = new StandardApiError(
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Ocorreu um erro interno inesperado no servidor."
        );

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(error);
    }
}
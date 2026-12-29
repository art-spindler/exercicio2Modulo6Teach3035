package com.exerciciosmodulo6.exercicio2.exception;

import com.exerciciosmodulo6.exercicio2.dto.res.ExceptionDTORes;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.http.converter.HttpMessageNotReadableException;

import java.time.LocalDateTime;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ProdutoNaoEncontradoException.class)
    public ResponseEntity<ExceptionDTORes> tratarNaoEncontrado(ProdutoNaoEncontradoException ex) {
        return criarResposta(HttpStatus.NOT_FOUND, ex.getMessage());
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ExceptionDTORes> tratarArgumentoInvalido(IllegalArgumentException ex) {
        return criarResposta(HttpStatus.BAD_REQUEST, ex.getMessage());
    }

    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ExceptionDTORes> tratarParametroInvalido(MethodArgumentTypeMismatchException ex) {
        return criarResposta(HttpStatus.BAD_REQUEST, "Parâmetro inválido: " + ex.getName());
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ExceptionDTORes> tratarCorpoInvalido(HttpMessageNotReadableException ex) {
        return criarResposta(HttpStatus.BAD_REQUEST, "Corpo da requisição ausente ou em formato inválido.");
    }

    private ResponseEntity<ExceptionDTORes> criarResposta(HttpStatus status, String mensagem) {
        ExceptionDTORes corpo = new ExceptionDTORes(
                status.value(), status.getReasonPhrase(), mensagem, LocalDateTime.now()
        );
        return ResponseEntity.status(status).body(corpo);
    }
}

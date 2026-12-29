package com.exerciciosmodulo6.exercicio2.exception;

public class ProdutoNaoEncontradoException extends RuntimeException {
    public ProdutoNaoEncontradoException(Long id) {
        super("Produto com ID " + id + " não foi encontrado.");
    }
}

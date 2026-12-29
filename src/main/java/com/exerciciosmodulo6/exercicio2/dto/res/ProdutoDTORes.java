package com.exerciciosmodulo6.exercicio2.dto.res;

import com.exerciciosmodulo6.exercicio2.model.Produto;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record ProdutoDTORes(Long id, String nome, BigDecimal preco, LocalDateTime dataCriacao) {
    public static ProdutoDTORes modelToDTO(Produto produto) {
        return new ProdutoDTORes(produto.getId(), produto.getNome(),
                produto.getPreco(), produto.getDataCriacao());
    }
}

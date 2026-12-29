package com.exerciciosmodulo6.exercicio2.dto.req;

import com.exerciciosmodulo6.exercicio2.model.Produto;
import java.math.BigDecimal;

public record ProdutoDTOReq(String nome, BigDecimal preco) {
    public Produto dtoToModel() {
        return new Produto(nome, preco);
    }
}

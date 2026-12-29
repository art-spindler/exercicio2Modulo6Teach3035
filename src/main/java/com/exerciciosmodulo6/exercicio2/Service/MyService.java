package com.exerciciosmodulo6.exercicio2.service;

import com.exerciciosmodulo6.exercicio2.dto.req.ProdutoDTOReq;
import com.exerciciosmodulo6.exercicio2.dto.req.ProdutoDTOPatchReq;
import com.exerciciosmodulo6.exercicio2.dto.res.ProdutoDTORes;
import com.exerciciosmodulo6.exercicio2.exception.ProdutoNaoEncontradoException;
import com.exerciciosmodulo6.exercicio2.model.Produto;
import com.exerciciosmodulo6.exercicio2.repository.MyRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class MyService {

    private final MyRepository myRepository;

    public MyService(MyRepository myRepository) {
        this.myRepository = myRepository;
    }

    public List<ProdutoDTORes> findAll(LocalDateTime de, LocalDateTime ate) {
        if (de != null && ate != null && de.isAfter(ate)) {
            throw new IllegalArgumentException("A data inicial não pode ser posterior à data final.");
        }

        List<Produto> produtos;
        if (de != null && ate != null) {
            produtos = myRepository.findByDataCriacaoBetween(de, ate);
        } else if (de != null) {
            produtos = myRepository.findByDataCriacaoGreaterThanEqual(de);
        } else if (ate != null) {
            produtos = myRepository.findByDataCriacaoLessThanEqual(ate);
        } else {
            produtos = myRepository.findAll();
        }

        return produtos.stream().map(ProdutoDTORes::modelToDTO).toList();
    }

    public ProdutoDTORes findById(Long id) {
        return ProdutoDTORes.modelToDTO(buscarProduto(id));
    }

    public ProdutoDTORes create(ProdutoDTOReq produtoDTOReq) {
        validarNome(produtoDTOReq.nome());
        validarPreco(produtoDTOReq.preco());

        Produto produtoSalvo = myRepository.save(produtoDTOReq.dtoToModel());
        return ProdutoDTORes.modelToDTO(produtoSalvo);
    }

    public ProdutoDTORes update(Long id, ProdutoDTOPatchReq patch) {
        if (patch.nome() == null && patch.preco() == null) {
            throw new IllegalArgumentException("Informe ao menos o nome ou o preço para atualizar.");
        }

        Produto produto = buscarProduto(id);

        if (patch.nome() != null) {
            validarNome(patch.nome());
            produto.setNome(patch.nome());
        }
        if (patch.preco() != null) {
            validarPreco(patch.preco());
            produto.setPreco(patch.preco());
        }

        return ProdutoDTORes.modelToDTO(myRepository.save(produto));
    }

    public void delete(Long id) {
        Produto produto = buscarProduto(id);
        myRepository.delete(produto);
    }

    private Produto buscarProduto(Long id) {
        return myRepository.findById(id).orElseThrow(() -> new ProdutoNaoEncontradoException(id));
    }

    private void validarNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do produto é obrigatório.");
        }
    }

    private void validarPreco(BigDecimal preco) {
        if (preco == null || preco.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("O preço deve ser informado e não pode ser negativo.");
        }
    }
}

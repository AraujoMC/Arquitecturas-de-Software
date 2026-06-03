package com.aprendizagem.adapter.in.mapper;

import java.util.List;

import com.aprendizagem.adapter.in.rest.dto.ProdutoResponse;
import com.aprendizagem.domain.model.Produto;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProdutoMapper {
    
    public ProdutoResponse toResponse(Produto produto) {
        return new ProdutoResponse(
            produto.getId(),
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getQuantidade()
        );
    }

    public List<ProdutoResponse> toResponseList(List<Produto> produtos){
        return produtos.stream()
                .map(this::toResponse)
                .toList();
    }
}

package com.aprendizagem.adapter.out.persistence.mapper;

import com.aprendizagem.adapter.out.persistence.ProdutoEntity;
import com.aprendizagem.domain.model.Produto;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ProdutoEntityMapper {
    
    public Produto toDomain(ProdutoEntity entity){
        return new Produto(
            entity.getId(),
            entity.getNome(),
            entity.getDescricao(),
            entity.getPreco(),
            entity.getQuantidade()
        );
    }

    public ProdutoEntity toEntity(Produto produto){
        return new ProdutoEntity(
            produto.getId(),
            produto.getNome(),
            produto.getDescricao(),
            produto.getPreco(),
            produto.getQuantidade()
        );
    }
}

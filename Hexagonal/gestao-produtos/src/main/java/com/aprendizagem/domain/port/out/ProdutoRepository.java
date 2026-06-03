package com.aprendizagem.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.aprendizagem.domain.model.Produto;

public interface ProdutoRepository{
  
    Produto salvar(Produto produto);
    List<Produto> listarTodos();
    Optional<Produto> buscarPorId(Long id);
    void apagar(Long id);
    boolean existePorId(Long id);
}
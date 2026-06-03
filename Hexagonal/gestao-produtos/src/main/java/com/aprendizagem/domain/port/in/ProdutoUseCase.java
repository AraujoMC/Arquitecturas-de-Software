package com.aprendizagem.domain.port.in;

import java.math.BigDecimal;
import java.util.List;

import com.aprendizagem.domain.model.Produto;

public interface ProdutoUseCase {
    
    Produto criarProduto(String nome, String descricao, BigDecimal preco, int quantidade);
    List<Produto> listarProduts();
    Produto buscarPorId(Long id);
    Produto atualizarPreco(Long id, BigDecimal novoPreco);
    void apagarProduto(Long id);
}

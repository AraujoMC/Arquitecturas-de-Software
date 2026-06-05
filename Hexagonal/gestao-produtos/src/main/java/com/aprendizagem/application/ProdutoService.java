package com.aprendizagem.application;

import java.math.BigDecimal;
import java.util.List;

import com.aprendizagem.domain.exception.ProdutoNotFoundException;
import com.aprendizagem.domain.model.Produto;
import com.aprendizagem.domain.port.in.ProdutoUseCase;
import com.aprendizagem.domain.port.out.ProdutoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.transaction.Transactional;

@ApplicationScoped
public class ProdutoService implements ProdutoUseCase {
    
    private final ProdutoRepository repository;

    public ProdutoService(ProdutoRepository repository){
        this.repository = repository;
    }

    @Override
    @Transactional
    public Produto criarProduto(String nome, String descricao, BigDecimal preco, int quantidade) {
        Produto produto = new Produto(null, nome, descricao, preco, quantidade);
        return repository.salvar(produto);
    }

    @Override
    public List<Produto> listarProduts() {
        return repository.listarTodos();
    }

    @Override
    public Produto buscarPorId(Long id) {
        return repository.buscarPorId(id)
            .orElseThrow(() -> new ProdutoNotFoundException(id));
    }

    @Override
    @Transactional
    public Produto atualizarPreco(Long id, BigDecimal novoPreco) {
        Produto produto = buscarPorId(id);
        produto.atualizarPreco(novoPreco);
        return repository.salvar(produto);
    }

    @Override
    @Transactional
    public void apagarProduto(Long id) {
        if (!repository.existePorId(id)){
            throw new ProdutoNotFoundException(id);
        }
        repository.apagar(id);
    }

    
}

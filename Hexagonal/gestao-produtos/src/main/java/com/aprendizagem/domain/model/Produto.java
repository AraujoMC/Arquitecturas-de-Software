package com.aprendizagem.domain.model;

import java.math.BigDecimal;

public class Produto {
    
    private Long id;
    private String nome;
    private String descricao;
    private BigDecimal preco;
    private int quantidade;

    public Produto(Long id, String nome, String descricao, BigDecimal preco, int quantidade){
        this.id = id;
        this.nome = nome;
        this.descricao = descricao;
        this.preco = preco;
        this.quantidade = quantidade;
    }

    public void atualizarPreco(BigDecimal novoPreco){
        if (novoPreco == null || novoPreco.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("preco deve ser maior do que zero");
        }
        this.preco = novoPreco;
    }

    public Long getId() {return id;}
    public String getNome(){return nome;}
    public String getDescricao(){return descricao;}
    public BigDecimal getPreco(){return preco;}
    public int getQuantidade(){ return quantidade;}
}

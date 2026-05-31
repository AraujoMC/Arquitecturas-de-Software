package com.aprendizagem.domain.model;

public class Tarefa{

    private Long id;
    private String titulo;
    private String descricao;
    private boolean concluida;

    public Tarefa(Long id, String titulo, String descricao){
        
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false;
    }

    public void concluir() {
        this.concluida = true;
    }

    public Long getId() {return id; }
    public String getTitulo() {return titulo; }
    public String getDescricao() { return descricao; }
    public boolean isConcluida() {return concluida; }
}
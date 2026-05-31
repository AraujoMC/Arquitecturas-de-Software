package com.aprendizagem.domain.port.in;

import java.util.List;

import com.aprendizagem.domain.model.Tarefa;

public interface TarefaUseCase {
    Tarefa criarTarefa(String titulo, String descricao);
    List<Tarefa> listarTarefas();
    Tarefa concluirTarefa(Long id);
}

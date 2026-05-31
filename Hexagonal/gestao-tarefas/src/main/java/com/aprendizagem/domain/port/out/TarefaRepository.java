package com.aprendizagem.domain.port.out;

import java.util.List;
import java.util.Optional;

import com.aprendizagem.domain.model.Tarefa;

public interface TarefaRepository {
    
    Tarefa salvar(Tarefa tarefa);
    List<Tarefa> listarTodas();
    Optional<Tarefa> buscarPorId(Long id);
}
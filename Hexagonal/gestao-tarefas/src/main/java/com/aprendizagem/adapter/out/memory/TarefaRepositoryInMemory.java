package com.aprendizagem.adapter.out.memory;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import com.aprendizagem.domain.model.Tarefa;
import com.aprendizagem.domain.port.out.TarefaRepository;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TarefaRepositoryInMemory implements TarefaRepository {

    private final Map<Long, Tarefa> armazenamento = new HashMap<>();

    @Override
    public Tarefa salvar(Tarefa tarefa) {
        armazenamento.put(tarefa.getId() , tarefa);
        return tarefa;
    }

    @Override
    public List<Tarefa> listarTodas() {
        return new ArrayList<>(armazenamento.values());
    }

    @Override
    public Optional<Tarefa> buscarPorId(Long id) {
        return Optional.ofNullable(armazenamento.get(id));
    }   
    
}

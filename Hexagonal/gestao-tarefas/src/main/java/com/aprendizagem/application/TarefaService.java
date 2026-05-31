package com.aprendizagem.application;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import com.aprendizagem.domain.model.Tarefa;
import com.aprendizagem.domain.port.in.TarefaUseCase;
import com.aprendizagem.domain.port.out.TarefaRepository;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class TarefaService implements TarefaUseCase {


    private final TarefaRepository repository;
    private final AtomicLong contador = new AtomicLong(1);


    public TarefaService(TarefaRepository repository){
        this.repository = repository;
    }

    @Override
    public Tarefa criarTarefa(String titulo, String descricao) {
        Tarefa tarefa = new Tarefa(contador.getAndIncrement(), titulo, descricao);
        return repository.salvar(tarefa);
    }

    @Override
    public List<Tarefa> listarTarefas() {
        return repository.listarTodas();
    }

    @Override
    public Tarefa concluirTarefa(Long id) {
        Tarefa tarefa = repository.buscarPorId(id)
        .orElseThrow(() -> new RuntimeException("Tarefa nao encontrada: " + id));
        tarefa.concluir();
        return repository.salvar(tarefa);
    }
    
}

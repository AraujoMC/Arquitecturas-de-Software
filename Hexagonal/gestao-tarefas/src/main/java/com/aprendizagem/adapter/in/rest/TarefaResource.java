package com.aprendizagem.adapter.in.rest;

import java.util.List;

import com.aprendizagem.domain.model.Tarefa;
import com.aprendizagem.domain.port.in.TarefaUseCase;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/tarefas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TarefaResource {
    
    private final TarefaUseCase tarefaUseCase;

    public TarefaResource(TarefaUseCase tarefaUseCase){
        this.tarefaUseCase = tarefaUseCase;
    }

    @POST
    public Response criar(CriarTarefaRequest request){
        Tarefa tarefa = tarefaUseCase.criarTarefa(request.titulo(), request.descricao());
        return Response.status(201).entity(tarefa).build();
    }

    @GET
    public List<Tarefa> listar() {
        return tarefaUseCase.listarTarefas();
    }

    @PATCH
    @Path("/{id}/concluir")
    public Tarefa concluir(@PathParam("id") Long id){
        return tarefaUseCase.concluirTarefa(id);
    }

    public record CriarTarefaRequest(String titulo, String descricao) {}
}

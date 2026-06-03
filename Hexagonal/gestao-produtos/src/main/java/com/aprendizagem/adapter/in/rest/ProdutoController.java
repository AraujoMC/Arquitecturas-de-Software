package com.aprendizagem.adapter.in.rest;

import java.util.List;

import com.aprendizagem.adapter.in.mapper.ProdutoMapper;
import com.aprendizagem.adapter.in.rest.dto.AtualizarPrecoRequest;
import com.aprendizagem.adapter.in.rest.dto.CriarProdutoRequest;
import com.aprendizagem.adapter.in.rest.dto.ProdutoResponse;
import com.aprendizagem.domain.port.in.ProdutoUseCase;

import jakarta.validation.Valid;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.PATCH;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/produtos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProdutoController {
    
    private final ProdutoUseCase produtoUseCase;
    private final ProdutoMapper mapper;

    public ProdutoController(ProdutoUseCase produtoUseCase, ProdutoMapper mapper){
        this.produtoUseCase = produtoUseCase;
        this.mapper = mapper;
    }

    @POST
    public Response criar(@Valid CriarProdutoRequest request){
        var produto = produtoUseCase.criarProduto(
            request.nome(),
            request.descricao(),
            request.preco(),
            request.quantidade());

            return Response.status(201)
            .entity(mapper.toResponse(produto))
            .build();
    }

    @GET
    public List<ProdutoResponse> listar() {
        return mapper.toResponseList(produtoUseCase.listarProduts());
    }

    @GET
    @Path("/{id}")
    public ProdutoResponse buscarPorId(@PathParam("id") Long id){
        return mapper.toResponse(produtoUseCase.buscarPorId(id));
    }

    @PATCH
    @Path("/{id}/preco")
    public ProdutoResponse atualizarPreco(@PathParam("id") Long id, @Valid AtualizarPrecoRequest request){
        return mapper.toResponse(produtoUseCase.atualizarPreco(id, request.preco()));
    }

    @DELETE
    @Path("/{id}")
    public Response apagar(@PathParam("id") Long id){
        produtoUseCase.apagarProduto(id);
        return Response.noContent().build();
    }

}

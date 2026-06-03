package com.aprendizagem.adapter.in.exception;

import java.util.Map;
import java.util.stream.Collectors;

import com.aprendizagem.domain.exception.ProdutoNotFoundException;

import jakarta.validation.ConstraintViolationException;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.ext.ExceptionMapper;
import jakarta.ws.rs.ext.Provider;


@Provider
public class GlobalExceptionHandler implements ExceptionMapper<RuntimeException> {

    @Override
    public Response toResponse(RuntimeException exception) {
        
        if (exception instanceof ProdutoNotFoundException ex){
            return Response.status(404)
            .entity(Map.of("erro", ex.getMessage()))
            .build();
        }

        if (exception instanceof ConstraintViolationException ex){
            String erros = ex.getConstraintViolations()
                    .stream()
                    .map(v -> v.getPropertyPath() + ": " + v.getMessage())
                    .collect(Collectors.joining(", "));
            return Response.status(400)
                    .entity(Map.of("erro", erros))
                    .build();

        }

        if(exception instanceof IllegalArgumentException ex){
            return Response.status(400)
                    .entity(Map.of("erro", ex.getMessage()))
                    .build();
        }
        return Response.status(500)
        .entity(Map.of("erro", "Erro interno do servidor"))
        .build();
    }

    
}

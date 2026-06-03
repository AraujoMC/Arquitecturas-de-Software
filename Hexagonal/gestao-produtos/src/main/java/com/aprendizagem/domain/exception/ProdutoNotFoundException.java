package com.aprendizagem.domain.exception;

public class ProdutoNotFoundException extends ProdutoException{

    public ProdutoNotFoundException(Long id) {
        super("Produto não encontrado com id: " + id);
    }
    

}

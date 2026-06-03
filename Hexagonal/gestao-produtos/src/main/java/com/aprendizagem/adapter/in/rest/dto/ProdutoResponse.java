package com.aprendizagem.adapter.in.rest.dto;

import java.math.BigDecimal;

public record ProdutoResponse(
    Long id,
    String nome,
    String descricao,
    BigDecimal preco,
    int quantidade
) {}

package com.aprendizagem.adapter.in.rest.dto;

import java.math.BigDecimal;

import jakarta.validation.constraints.*;

public record CriarProdutoRequest(

    @NotBlank(message = "Nome e obrigatorio")
    String nome,

    String descricao,

    @NotNull(message = "Preco e obrigatório")
    @DecimalMin(value = "0.01", message = "O preço deve ser maior do que zero")
    BigDecimal preco,

    @Min(value = 0, message = "A quantidade nao pode ser negativa")
    int quantidade

) {}

package com.senai.lucasreis.dto;

import java.math.BigDecimal;
import java.time.LocalDate;

import com.senai.lucasreis.model.enums.FormaPagamento;
import com.senai.lucasreis.model.enums.StatusPagamento;

public record PagamentoResponseDTO(
    Long id,
    LocalDate data_pagamento,
    BigDecimal valor,
    StatusPagamento status,
    FormaPagamento formaPagamento,
    AlunoResponseListDTO aluno
) {}

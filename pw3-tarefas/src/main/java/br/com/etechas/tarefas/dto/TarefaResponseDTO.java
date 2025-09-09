package br.com.etechas.tarefas.dto;

import br.com.etechas.tarefas.enums.StatusEnum;
import lombok.Data;

import java.time.LocalDate;


public record TarefaResponseDTO(
        Long id,
        String titulo,
        String responsavel,
        String descricao,
        LocalDate dataLimite,
        StatusEnum status
) {
}

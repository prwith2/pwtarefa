package br.com.etechas.tarefas.mapper;

import br.com.etechas.tarefas.dto.TarefaResponseDTO;
import br.com.etechas.tarefas.entity.Tarefa;
import br.com.etechas.tarefas.enums.StatusEnum;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2025-09-09T10:38:12-0300",
    comments = "version: 1.5.5.Final, compiler: javac, environment: Java 21.0.5 (Oracle Corporation)"
)
@Component
public class TarefaMapperImpl implements TarefaMapper {

    @Override
    public List<TarefaResponseDTO> toResponseDTOList(List<Tarefa> tarefa) {
        if ( tarefa == null ) {
            return null;
        }

        List<TarefaResponseDTO> list = new ArrayList<TarefaResponseDTO>( tarefa.size() );
        for ( Tarefa tarefa1 : tarefa ) {
            list.add( tarefaToTarefaResponseDTO( tarefa1 ) );
        }

        return list;
    }

    protected TarefaResponseDTO tarefaToTarefaResponseDTO(Tarefa tarefa) {
        if ( tarefa == null ) {
            return null;
        }

        Long id = null;
        String titulo = null;
        String responsavel = null;
        String descricao = null;
        LocalDate dataLimite = null;
        StatusEnum status = null;

        id = tarefa.getId();
        titulo = tarefa.getTitulo();
        responsavel = tarefa.getResponsavel();
        descricao = tarefa.getDescricao();
        dataLimite = tarefa.getDataLimite();
        status = tarefa.getStatus();

        TarefaResponseDTO tarefaResponseDTO = new TarefaResponseDTO( id, titulo, responsavel, descricao, dataLimite, status );

        return tarefaResponseDTO;
    }
}

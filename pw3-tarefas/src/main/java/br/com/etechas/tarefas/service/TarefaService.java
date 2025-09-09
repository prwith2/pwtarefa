// Paulo Renan Barroso Guerra e Pedro Ludovic Nascimento Lima
package br.com.etechas.tarefas.service;

import br.com.etechas.tarefas.dto.TarefaResponseDTO;
import br.com.etechas.tarefas.entity.Tarefa;
import br.com.etechas.tarefas.enums.StatusEnum;
import br.com.etechas.tarefas.mapper.TarefaMapper;
import br.com.etechas.tarefas.repository.TarefaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class TarefaService {

    @Autowired
    private TarefaRepository repository;

    public TarefaService(TarefaRepository tarefaRepository) {
        this.repository = tarefaRepository;
    }

    @Autowired
    private TarefaMapper tarefaMapper;

    public List<TarefaResponseDTO> findAll() {
        return tarefaMapper.toResponseDTOList(repository.findAll());
    }
       public boolean excluirPorId(Long id) {
            var tarefa = repository.findById(id);
            if(tarefa.isEmpty()){
                return false;
            }
            if(tarefa.isPresent() && tarefa.get().isPending()){
               repository.deleteById(id);
               return true;
           }
            return false;
       }
    public Tarefa cadastrarTarefa(TarefaResponseDTO dto) {
        if (dto.dataLimite().isBefore(LocalDate.now())) {
            throw new RuntimeException("A data limite não pode ser anterior à data atual.");
        }
        Tarefa tarefa = new Tarefa();
        tarefa.setTitulo(dto.titulo());
        tarefa.setDescricao(dto.descricao());
        tarefa.setResponsavel(dto.responsavel());
        tarefa.setDataLimite(dto.dataLimite());
        tarefa.setStatus(StatusEnum.PENDING);

        return repository.save(tarefa);
    }
}




//    public boolean excluirPorId(Long id) {
//       Optional<Tarefa> tarefaOpt = repository.findById(id);
//
//        if (tarefaOpt.isEmpty()) {
//          return false;
//        }
//
//        Tarefa tarefa = tarefaOpt.get();
//
//        if (tarefa.getStatus() != StatusEnum.PENDING) {
//            throw new RuntimeException("Tarefa em progresso ou concluída");
//        }
//
//        repository.deleteById(id);
//        return true;
//    }
//}

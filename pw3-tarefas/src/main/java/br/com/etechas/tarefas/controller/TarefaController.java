// Paulo Renan Barroso Guerra e Pedro Ludovic Nascimento Lima
package br.com.etechas.tarefas.controller;

import br.com.etechas.tarefas.dto.TarefaResponseDTO;
import br.com.etechas.tarefas.entity.Tarefa;
import br.com.etechas.tarefas.service.TarefaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/tarefas")
public class TarefaController {

    @Autowired
    private TarefaService service;

    @GetMapping
    public List<TarefaResponseDTO> listar() {
        return service.findAll();
    }

    @PostMapping
    public ResponseEntity<Tarefa> cadastrar(@RequestBody TarefaResponseDTO dto) {
        try {
            Tarefa tarefa = service.cadastrarTarefa(dto);
            return ResponseEntity.status(HttpStatus.CREATED).body(tarefa);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluirTarefa(@PathVariable Long id) {
        try {
            boolean excluida = service.excluirPorId(id);

            if (excluida) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.notFound().build();
            }

        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }

    }
}

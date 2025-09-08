package br.com.seuusuario.tarefasapi.controller;

import br.com.seuusuario.tarefasapi.model.Tarefa;
import br.com.seuusuario.tarefasapi.repository.TarefaRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tarefas")
public class TarefaController {

    private final TarefaRepository repo;

    public TarefaController(TarefaRepository repo) {
        this.repo = repo;
    }

    // Listar todas
    @GetMapping
    public List<Tarefa> listar() {
        return repo.findAll();
    }

    // Buscar por ID
    @GetMapping("/{id}")
    public ResponseEntity<Tarefa> obter(@PathVariable Long id) {
        return repo.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // Criar
    @PostMapping
    public ResponseEntity<Tarefa> criar(@Valid @RequestBody Tarefa body) {
        Tarefa salva = repo.save(body);
        return ResponseEntity
                .created(URI.create("/api/tarefas/" + salva.getId()))
                .body(salva);
    }

    // Atualizar
    @PutMapping("/{id}")
    public ResponseEntity<Tarefa> atualizar(@PathVariable Long id, @Valid @RequestBody Tarefa body) {
        return repo.findById(id)
                .map(existente -> {
                    existente.setNome(body.getNome());
                    existente.setDataEntrega(body.getDataEntrega());
                    existente.setResponsavel(body.getResponsavel());
                    return ResponseEntity.ok(repo.save(existente));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // Remover
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        if (!repo.existsById(id)) {
            return ResponseEntity.notFound().build(); // 404
        }
        repo.deleteById(id);
        return ResponseEntity.noContent().build();    // 204
    }
}

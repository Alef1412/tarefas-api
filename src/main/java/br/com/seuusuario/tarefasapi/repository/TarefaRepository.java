package br.com.seuusuario.tarefasapi.repository;

import br.com.seuusuario.tarefasapi.model.Tarefa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TarefaRepository extends JpaRepository<Tarefa, Long> { }

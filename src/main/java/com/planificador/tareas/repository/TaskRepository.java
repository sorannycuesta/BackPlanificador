package com.planificador.tareas.repository;

import com.planificador.tareas.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Siempre en el mismo orden: PostgreSQL no garantiza ninguno si no se pide
    List<Task> findAllByOrderByIdAsc();
}
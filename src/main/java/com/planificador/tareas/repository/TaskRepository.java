package com.planificador.tareas.repository;

import com.planificador.tareas.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

public interface TaskRepository extends JpaRepository<Task, Long> {

    // Siempre en el mismo orden: PostgreSQL no garantiza ninguno si no se pide
    List<Task> findAllByOrderByIdAsc();

    // Elimina con una sola consulta y devuelve cuántas filas borró (0 = no existía)
    @Modifying
    @Transactional
    @Query("DELETE FROM Task t WHERE t.id = :id")
    int deleteTaskById(@Param("id") Long id);
}
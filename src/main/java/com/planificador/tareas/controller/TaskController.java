package com.planificador.tareas.controller;

import com.planificador.tareas.model.Task;
import com.planificador.tareas.repository.TaskRepository;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

// El CORS se configura en config/CorsConfig.java
@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    private final TaskRepository taskRepository;

    public TaskController(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    // 1. Obtener todas las tareas (GET /api/tasks)
    @GetMapping
    public ResponseEntity<List<Task>> getAllTasks() {
        return ResponseEntity.ok(taskRepository.findAllByOrderByIdAsc());
    }

    // 2. Crear una nueva tarea (POST /api/tasks)
    @PostMapping
    public ResponseEntity<Task> createTask(@Valid @RequestBody Task task) {
        task.setId(null); // el id lo asigna la base de datos, nunca el cliente
        Task savedTask = taskRepository.save(task);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedTask);
    }

    // 3. Actualizar una tarea existente (PUT /api/tasks/{id})
    @PutMapping("/{id}")
    @Transactional // buscar y guardar en la misma transacción y la misma conexión
    public ResponseEntity<Task> updateTask(@PathVariable Long id, @Valid @RequestBody Task taskDetails) {
        Task existingTask = taskRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "La tarea no existe"));

        existingTask.setName(taskDetails.getName());
        existingTask.setDescription(taskDetails.getDescription());
        existingTask.setDueDate(taskDetails.getDueDate());
        existingTask.setStatus(taskDetails.getStatus());
        existingTask.setCategory(taskDetails.getCategory());
        existingTask.setPriority(taskDetails.getPriority());
        existingTask.setPreviousStatus(taskDetails.getPreviousStatus());

        return ResponseEntity.ok(taskRepository.save(existingTask));
    }

    // 4. Eliminar una tarea (DELETE /api/tasks/{id})
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        // Una sola consulta a la base de datos (antes eran tres)
        if (taskRepository.deleteTaskById(id) == 0) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "La tarea no existe");
        }
        return ResponseEntity.noContent().build();
    }
}
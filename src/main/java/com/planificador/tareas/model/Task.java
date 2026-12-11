package com.planificador.tareas.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    @Size(max = 100, message = "El nombre no puede superar los 100 caracteres")
    @Column(name = "name", nullable = false)
    private String name;

    @Size(max = 500, message = "La descripción no puede superar los 500 caracteres")
    @Column(name = "description", length = 500)
    private String description;

    @NotNull(message = "La fecha de entrega es requerida")
    @Column(name = "due_date", nullable = false)
    private LocalDate dueDate;

    @NotBlank(message = "El estado no puede estar vacío")
    @Pattern(regexp = "PORHACER|ENPROGRESO|DONE",
            message = "El estado debe ser PORHACER, ENPROGRESO o DONE")
    @Column(name = "status", nullable = false)
    private String status;

    // Opcional: las tareas antiguas pueden tenerla vacía (null)
    @Size(max = 50, message = "La categoría no puede superar los 50 caracteres")
    @Column(name = "category", length = 50)
    private String category;

    // Opcional: Alta, Media o Baja
    @Pattern(regexp = "Alta|Media|Baja", message = "La prioridad debe ser Alta, Media o Baja")
    @Column(name = "priority", length = 10)
    private String priority;

    // Estado en el que estaba antes de completarse; sirve para "Desmarcar"
    @Pattern(regexp = "PORHACER|ENPROGRESO",
            message = "El estado anterior debe ser PORHACER o ENPROGRESO")
    @Column(name = "previous_status", length = 20)
    private String previousStatus;

    public Task() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public void setDueDate(LocalDate dueDate) {
        this.dueDate = dueDate;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPriority() {
        return priority;
    }

    public void setPriority(String priority) {
        this.priority = priority;
    }

    public String getPreviousStatus() {
        return previousStatus;
    }

    public void setPreviousStatus(String previousStatus) {
        this.previousStatus = previousStatus;
    }
}
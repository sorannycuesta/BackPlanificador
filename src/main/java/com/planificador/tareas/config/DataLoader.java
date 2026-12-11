package com.planificador.tareas.config;

import com.planificador.tareas.model.Task;
import com.planificador.tareas.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.List;

// Al arrancar con la tabla vacía, carga tareas de ejemplo para que la demo se vea completa.
// Para desactivarlo: app.seed-demo-data=false (variable SEED_DEMO_DATA en Render).
@Component
public class DataLoader implements CommandLineRunner {

    private final TaskRepository taskRepository;

    @Value("${app.seed-demo-data:true}")
    private boolean seedDemoData;

    public DataLoader(TaskRepository taskRepository) {
        this.taskRepository = taskRepository;
    }

    @Override
    public void run(String... args) {
        if (!seedDemoData || taskRepository.count() > 0) {
            return;
        }

        // Las fechas se calculan desde hoy para que siempre haya atrasadas, de hoy y próximas
        LocalDate hoy = LocalDate.now(ZoneId.of("America/Bogota"));

        taskRepository.saveAll(List.of(
                tarea("Diseñar la página principal", "Maquetar la landing con la sección de servicios y el formulario de contacto.",
                        hoy.minusDays(1), "ENPROGRESO", "Website", "Alta", "PORHACER"),
                tarea("Preparar la presentación del proyecto", "Armar las diapositivas con la propuesta de valor y la demo en vivo.",
                        hoy, "PORHACER", "Diseño", "Alta", null),
                tarea("Definir la paleta de colores", "Elegir los colores principales y las tipografías de la marca.",
                        hoy.plusDays(1), "ENPROGRESO", "Branding", "Media", "PORHACER"),
                tarea("Crear el flujo de registro", "Dibujar los pasos desde el registro hasta la primera tarea creada.",
                        hoy.plusDays(2), "PORHACER", "App móvil", "Media", null),
                tarea("Documentar la API", "Describir los endpoints y ejemplos de uso en el README.",
                        hoy.plusDays(6), "PORHACER", "Website", "Baja", null),
                tarea("Revisar los wireframes", "Validar la estructura de pantallas y anotar los ajustes pedidos.",
                        hoy.minusDays(3), "DONE", "Diseño", "Media", "PORHACER"),
                tarea("Configurar el repositorio", "Crear el repositorio, la estructura de carpetas y el primer commit.",
                        hoy.minusDays(5), "DONE", "Website", "Baja", "PORHACER")
        ));
    }

    private Task tarea(String name, String description, LocalDate dueDate, String status,
                       String category, String priority, String previousStatus) {
        Task task = new Task();
        task.setName(name);
        task.setDescription(description);
        task.setDueDate(dueDate);
        task.setStatus(status);
        task.setCategory(category);
        task.setPriority(priority);
        task.setPreviousStatus(previousStatus);
        return task;
    }
}
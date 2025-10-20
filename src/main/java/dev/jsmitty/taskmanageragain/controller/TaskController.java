package dev.jsmitty.taskmanageragain.controller;

import dev.jsmitty.taskmanageragain.repository.TaskRepository;
import dev.jsmitty.taskmanageragain.domain.Task;
import dev.jsmitty.taskmanageragain.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;


    @Autowired
    private TaskRepository taskRepository;


    @GetMapping
    public List<Task> getAllTasks(@RequestParam(required = false) Long higher, @RequestParam(required = false) Long less) {
       if (higher != null) {
           return taskRepository.findByPriorityGreaterThan(higher);
       }
       if (less != null) {
           return taskRepository.findByPriorityLessThan(less);
       }
        return taskRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Task> getTaskById(@PathVariable Long id) {
        return taskService.findTaskById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());

    }

    @PostMapping
    public ResponseEntity<Task> addTask(@RequestBody Task task) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.createTask(task));
    }

    @PutMapping("/toggle/{id}")
    public ResponseEntity<Task> toggleTaskCompletion(@PathVariable Long id) {
        return taskService.findTaskById(id)
                .map(t -> {
                    taskService.toggleCompletion(t);
                    return ResponseEntity.ok(t);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        return taskRepository.findById(id)
                .map(task -> {
                    taskRepository.delete(task);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

}

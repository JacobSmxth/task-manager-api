package dev.jsmitty.taskmanageragain.controller;

import dev.jsmitty.taskmanageragain.domain.Task;
import dev.jsmitty.taskmanageragain.dto.DeleteResponseDTO;
import dev.jsmitty.taskmanageragain.dto.TaskUpdateDTO;
import dev.jsmitty.taskmanageragain.exception.TaskNotFound;
import dev.jsmitty.taskmanageragain.service.TaskService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.List;

@RestController
@RequestMapping("/api/tasks")
public class TaskController {

    @Autowired
    private TaskService taskService;


    @GetMapping
    public List<Task> getAllTasks(@RequestParam(required = false) Long higher, @RequestParam(required = false) Long less, @RequestParam(required = false) String category) {
        if (higher != null && less != null && category != null && !category.isEmpty()) {
            return taskService.findTasksPriorityBetweenAndCategory(category, higher, less);
        } else if (higher != null && less != null) {
            return taskService.findTasksPriorityBetween(higher, less);
        } else if (higher != null && category != null && !category.isEmpty()) {
            return taskService.findTasksPriorityGreaterAndCategory(category, higher);
        } else if (less != null && category != null && !category.isEmpty()) {
            return  taskService.findTasksPriorityLessAndCategory(category, less);
        } else if (category != null && !category.isEmpty()) {
            return taskService.findTasksByCategory(category);
        } else if (higher != null) {
            return taskService.findTasksHigher(higher);
        } else if (less != null) {
            return taskService.findTasksLess(less);
        }
        return taskService.findTasks();
    }

    @GetMapping("/{id}")
    public Task getTaskById(@PathVariable Long id) {
        return taskService.findTaskById(id);
    }

    @PostMapping
    public ResponseEntity<Task> addTask(@Valid @RequestBody Task task) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(taskService.createTask(task));
    }

    @PutMapping("/toggle/{id}")
    public Task toggleTaskCompletion(@PathVariable Long id) {
        return taskService.toggleCompletion(id);
    }

    @PatchMapping("/{id}")
    public Task updateTask(@PathVariable Long id, @Valid @RequestBody TaskUpdateDTO dto) {
        return taskService.updateTask(id, dto);
    }


    @DeleteMapping("/{id}")
    public DeleteResponseDTO deleteTask(@PathVariable Long id) {
        return taskService.deleteTask(id);
    }

}

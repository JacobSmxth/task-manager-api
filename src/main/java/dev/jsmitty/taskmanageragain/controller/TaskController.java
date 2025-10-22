package dev.jsmitty.taskmanageragain.controller;

import dev.jsmitty.taskmanageragain.domain.Task;
import dev.jsmitty.taskmanageragain.service.TaskService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @PatchMapping("/{id}/priority")
    public ResponseEntity<Task> changeTaskPriority(@PathVariable Long id, @RequestParam(required = true) Long value) {
        if (value == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return taskService.findTaskById(id)
                .map(t -> {
                    taskService.changePriority(t, value);
                    return ResponseEntity.ok(t);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/category")
    public ResponseEntity<Task> changeTaskCategory(@PathVariable Long id, @RequestParam(required = true) String value) {
        if (value == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return taskService.findTaskById(id)
                .map(t -> {
                    taskService.changeCategory(t, value);
                    return ResponseEntity.ok(t);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/name")
    public ResponseEntity<Task> changeTaskName(@PathVariable Long id, @RequestParam(required = true) String value) {
        if (value == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).build();
        }
        return taskService.findTaskById(id)
                .map(t -> {
                    taskService.changeName(t, value);
                    return ResponseEntity.ok(t);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTask(@PathVariable Long id) {
        return taskService.findTaskByIdIncludingDeleted(id)
                .map(task -> {
                    taskService.deleteTask(task);
                    return ResponseEntity.noContent().<Void>build();
                })
                .orElse(ResponseEntity.notFound().build());
    }

}

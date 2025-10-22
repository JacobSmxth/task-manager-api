package dev.jsmitty.taskmanageragain.service;

import dev.jsmitty.taskmanageragain.domain.Task;
import dev.jsmitty.taskmanageragain.dto.TaskUpdateDTO;
import dev.jsmitty.taskmanageragain.exception.TaskNotFound;
import dev.jsmitty.taskmanageragain.exception.TaskWasDeleted;
import dev.jsmitty.taskmanageragain.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Optional;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;


    @Transactional
    public Task createTask(Task newTask) {
        return taskRepository.save(newTask);
    }

    public List<Task> findTasksIncludingDeleted() {
        return taskRepository.findAll();
    }

    public Optional<Task> findTaskByIdIncludingDeleted(Long id) {
        return taskRepository.findById(id);
    }

    public List<Task> findTasks() {
        return taskRepository.findByDeletedAtIsNull();
    }

    public List<Task> findTasksByCategory(String category) {
        return taskRepository.findByCategoryAndDeletedAtIsNull(category);
    }

    public List<Task> findTasksHigher(Long threshold) {
        return taskRepository.findByPriorityGreaterThanAndDeletedAtIsNull(threshold);
    }

    public List<Task> findTasksLess(Long threshold) {
        return taskRepository.findByPriorityLessThanAndDeletedAtIsNull(threshold);
    }

    public List<Task> findTasksPriorityBetween(Long min, Long max) {
        return taskRepository.findByPriorityBetweenAndDeletedAtIsNull(min, max);
    }

    public List<Task> findTasksPriorityBetweenAndCategory(String category, Long min, Long max) {
        return taskRepository.findByCategoryAndPriorityBetweenAndDeletedAtIsNull(category, min, max);
    }

    public List<Task> findTasksPriorityGreaterAndCategory(String category, Long threshold) {
        return taskRepository.findByCategoryAndPriorityGreaterThanAndDeletedAtIsNull(category, threshold);
    }

    public List<Task> findTasksPriorityLessAndCategory(String category, Long threshold) {
        return taskRepository.findByCategoryAndPriorityLessThanAndDeletedAtIsNull(category, threshold);
    }

    public Task findTaskById(Long id) {
        return taskRepository.findByIdAndDeletedAtIsNull(id)
                .orElseThrow(() -> new TaskNotFound("Task was not found with ID: " + id));
    }


    @Transactional
    public Task toggleCompletion(Long id) {
        Task newTask = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFound("Task was not found with ID: " + id));
        if (newTask.getDeletedAt() != null) {
            throw new TaskWasDeleted("Can't toggle completion on a deleted task");
        }

        if (newTask.getCompleted()) {
            newTask.setCompleted(false);
            newTask.setCompletedAt(null);
        } else {
            newTask.setCompleted(true);
            newTask.setCompletedAt(LocalDateTime.now());
        }
        return newTask;
    }

    // Soft Delete
    @Transactional
    public HashMap<String, Object> deleteTask(Long id) {
        HashMap<String, Object> response = new HashMap<>();
        Task deletedTask = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFound("Task was not found with ID: " + id));
        if (deletedTask.getDeletedAt() == null) {
            LocalDateTime synced = LocalDateTime.now();
            response.put("task", deletedTask);
            response.put("timestamp", synced);
            response.put("status", "deleted");
            deletedTask.setDeletedAt(synced);
        } else {
            response.put("task", deletedTask);
            response.put("timestamp", LocalDateTime.now());
            response.put("status", "restored");
            deletedTask.setDeletedAt(null);
        }
        taskRepository.save(deletedTask);

        return response;
    }


    @Transactional
    public Task updateTask(Long id, TaskUpdateDTO dto) {
        Task task = taskRepository.findById(id)
                .orElseThrow(() -> new TaskNotFound("Task was not found with ID: " + id));
        if (task.getDeletedAt() != null) {
            throw new TaskWasDeleted("Can't update a task that was deleted");
        }
        if (dto.getCategory() != null) {
            task.setCategory(dto.getCategory());
        }
        if (dto.getName() != null) {
            task.setName(dto.getName());
        }
        if (dto.getPriority() != null) {
            task.setPriority(dto.getPriority());
        }
        taskRepository.save(task);
        return task;
    }




}

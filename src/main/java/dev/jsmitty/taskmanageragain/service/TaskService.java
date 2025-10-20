package dev.jsmitty.taskmanageragain.service;

import dev.jsmitty.taskmanageragain.domain.Task;
import dev.jsmitty.taskmanageragain.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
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
    public List<Task> findTasksHigher(Long threshold) {
        return taskRepository.findByPriorityGreaterThanAndDeletedAtIsNull(threshold);
    }
    public List<Task> findTasksLess(Long threshold) {
        return taskRepository.findByPriorityLessThanAndDeletedAtIsNull(threshold);
    }


    public Optional<Task> findTaskById(Long id) {
        return taskRepository.findByIdAndDeletedAtIsNull(id);
    }


    @Transactional
    public Task toggleCompletion(Task newTask) {
        if (newTask.getDeleted_at() != null) {
            throw new RuntimeException("Item is deleted");
        }
        if(newTask.getCompleted()) {
            newTask.setCompleted(false);
            newTask.setCompletedAt(null);
        } else {
            newTask.setCompleted(true);
            newTask.setCompletedAt(LocalDateTime.now());
        }

        return taskRepository.save(newTask);
    }

    // Soft Delete
    @Transactional
    public void deleteTask(Task deletedTask) {
        if (deletedTask.getDeleted_at() == null) {
            deletedTask.setDeletedAt(LocalDateTime.now());
        } else {
            deletedTask.setDeletedAt(null);
        }
        taskRepository.save(deletedTask);
    }



}

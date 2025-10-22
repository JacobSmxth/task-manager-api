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

    public Optional<Task> findTaskById(Long id) {
        return taskRepository.findByIdAndDeletedAtIsNull(id);
    }



    @Transactional
    public void toggleCompletion(Task newTask) {
        if (newTask.getDeletedAt() != null) {
            throw new RuntimeException("Item is deleted");
        }
        if(newTask.getCompleted()) {
            newTask.setCompleted(false);
            newTask.setCompletedAt(null);
        } else {
            newTask.setCompleted(true);
            newTask.setCompletedAt(LocalDateTime.now());
        }
    }

    // Soft Delete
    @Transactional
    public void deleteTask(Task deletedTask) {
        if (deletedTask.getDeletedAt() == null) {
            deletedTask.setDeletedAt(LocalDateTime.now());
        } else {
            deletedTask.setDeletedAt(null);
        }
        taskRepository.save(deletedTask);
    }


    @Transactional
    public void changePriority(Task task, Long newPriority) {
        if (task.getPriority() != newPriority) {
            task.setPriority(newPriority);
            taskRepository.save(task);
        }
    }

    @Transactional
    public void changeCategory(Task task, String newCategory) {
        if (!task.getCategory().equals(newCategory)) {
            task.setCategory(newCategory);
            taskRepository.save(task);
        }
    }

    @Transactional
    public void changeName(Task task, String newName) {
        if(!task.getName().equals(newName)) {
            task.setName(newName);
            taskRepository.save(task);
        }
    }



}

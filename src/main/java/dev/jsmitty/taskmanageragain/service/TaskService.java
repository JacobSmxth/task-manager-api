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

    public List<Task> findTasks() {
        return taskRepository.findAll();
    }
    public List<Task> findTasksHigher(Long threshold) {
        return taskRepository.findByPriorityGreaterThan(threshold);
    }
    public List<Task> findTasksLess(Long threshold) {
        return taskRepository.findByPriorityLessThan(threshold);
    }


    public Optional<Task> findTaskById(Long id) {
        return taskRepository.findById(id);
    }


    @Transactional
    public Task toggleCompletion(Task newTask) {
        if(newTask.getCompleted()) {
            newTask.setCompleted(false);
            newTask.setCompleted_at(null);
        } else {
            newTask.setCompleted(true);
            newTask.setCompleted_at(LocalDateTime.now());
        }

        return taskRepository.save(newTask);
    }

}

package dev.jsmitty.taskmanageragain.service;

import dev.jsmitty.taskmanageragain.domain.Task;
import dev.jsmitty.taskmanageragain.repository.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class TaskService {

    @Autowired
    private TaskRepository taskRepository;

    @Transactional
    public Task toggleCompletion(Task newTask) {
        if(newTask.getCompleted()) {
            newTask.setCompleted(false);
            newTask.setCompleted_at(null);
        } else if(!newTask.getCompleted()) {
            newTask.setCompleted(true);
            newTask.setCompleted_at(LocalDateTime.now());
        }

        return taskRepository.save(newTask);
    }
}

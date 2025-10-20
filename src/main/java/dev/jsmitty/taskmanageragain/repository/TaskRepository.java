package dev.jsmitty.taskmanageragain.repository;

import dev.jsmitty.taskmanageragain.domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;


public interface TaskRepository  extends JpaRepository<Task, Long> {
    List<Task> findByPriorityGreaterThan(Long priority);
    List<Task> findByPriorityLessThan(Long priority);
}

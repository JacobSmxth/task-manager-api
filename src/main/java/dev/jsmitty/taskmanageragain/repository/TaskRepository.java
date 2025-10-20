package dev.jsmitty.taskmanageragain.repository;

import dev.jsmitty.taskmanageragain.domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface TaskRepository  extends JpaRepository<Task, Long> {
    List<Task> findByPriorityGreaterThanAndDeletedAtIsNull(Long priority);
    List<Task> findByPriorityLessThanAndDeletedAtIsNull(Long priority);
    Optional<Task> findByIdAndDeletedAtIsNull(Long id);

    List<Task> findByDeletedAtIsNull();
}

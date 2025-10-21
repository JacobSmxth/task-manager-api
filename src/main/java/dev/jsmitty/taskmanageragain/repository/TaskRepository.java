package dev.jsmitty.taskmanageragain.repository;

import dev.jsmitty.taskmanageragain.domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;


public interface TaskRepository  extends JpaRepository<Task, Long> {
    List<Task> findByCategoryAndPriorityGreaterThanAndDeletedAtIsNull(String category, Long priority);
    List<Task> findByCategoryAndPriorityLessThanAndDeletedAtIsNull(String category, Long priority);
    List<Task> findByCategoryAndPriorityBetweenAndDeletedAtIsNull(String category, Long minPriority, Long maxPriority);
    List<Task> findByPriorityGreaterThanAndDeletedAtIsNull(Long priority);
    List<Task> findByPriorityLessThanAndDeletedAtIsNull(Long priority);
    List<Task> findByPriorityBetweenAndDeletedAtIsNull(Long minPriority, Long maxPriority);
    List<Task> findByCategoryAndDeletedAtIsNull(String category);
    Optional<Task> findByIdAndDeletedAtIsNull(Long id);
    List<Task> findByDeletedAtIsNull();
}

package dev.jsmitty.taskmanageragain;

import dev.jsmitty.taskmanageragain.domain.Task;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TaskRepository  extends JpaRepository<Long, Task> {
    List<Task> FindByPriority(Long priority);
}

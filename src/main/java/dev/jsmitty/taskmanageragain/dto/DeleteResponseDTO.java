package dev.jsmitty.taskmanageragain.dto;

import dev.jsmitty.taskmanageragain.domain.Task;

import java.time.LocalDateTime;

public class DeleteResponseDTO {
    private Task task;
    private LocalDateTime timestamp;
    private String status;

    public DeleteResponseDTO() {}

    public DeleteResponseDTO(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    public Task getTask() {
        return task;
    }
    public void setTask(Task task) {this.task = task;}

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
    public void setTimestamp(LocalDateTime timestamp) {this.timestamp = timestamp;}

    public String getStatus() {return status;}
    public void setStatus(String status) {this.status = status;}
}

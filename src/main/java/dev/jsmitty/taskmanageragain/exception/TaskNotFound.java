package dev.jsmitty.taskmanageragain.exception;

public class TaskNotFound extends RuntimeException {
    public TaskNotFound() {}

    public TaskNotFound(String message) {
        super(message);
    }
}

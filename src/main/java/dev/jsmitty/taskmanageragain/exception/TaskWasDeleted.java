package dev.jsmitty.taskmanageragain.exception;

public class TaskWasDeleted extends RuntimeException {

    public TaskWasDeleted() {}

    public TaskWasDeleted(String message) {
        super(message);
    }
}

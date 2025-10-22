package dev.jsmitty.taskmanageragain.exception;

import org.springframework.cglib.core.Local;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.MethodNotAllowedException;

import java.time.LocalDateTime;
import java.util.HashMap;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(value = MethodArgumentNotValidException.class)
    public ResponseEntity<HashMap<String, Object>> handleInvalidArgument(MethodArgumentNotValidException ex) {
        HashMap<String, Object> response = new HashMap<>();
        String errorMessage = ex.getBindingResult()    // Had to break apart this error message to get cleaner message
                        .getFieldErrors()
                        .stream()
                        .findFirst()
                        .map(e -> e.getDefaultMessage())
                        .orElse("Validation failed");
        response.put("status", HttpStatus.NOT_ACCEPTABLE.value());
        response.put("message", errorMessage);
        response.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_ACCEPTABLE).body(response);
    }

    @ExceptionHandler(value = TaskNotFound.class)
    public ResponseEntity<HashMap<String, Object>> handleNotFound(TaskNotFound ex) {
        HashMap<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.NOT_FOUND.value());
        response.put("message", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(value = TaskWasDeleted.class)
    public ResponseEntity<HashMap<String, Object>> handleWasDeleted(TaskWasDeleted ex) {
        HashMap<String, Object> response = new HashMap<>();
        response.put("status", HttpStatus.BAD_REQUEST.value());
        response.put("message", ex.getMessage());
        response.put("timestamp", LocalDateTime.now());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}

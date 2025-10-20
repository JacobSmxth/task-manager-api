package dev.jsmitty.taskmanageragain.domain;

import jakarta.persistence.*;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDateTime;

@Entity
public class Task {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Please make sure name is not blank!")
    private String name;

    @NotNull
    @Min(value = 1, message = "Please make sure priority is between 1-10")
    @Max(value = 10, message = "please make sure priority is between 1-10")
    private Long priority;

    private boolean completed;

    private LocalDateTime made_at;

    private LocalDateTime completed_at;

    public Task() {}

    public Task(String name, Long priority) {
        this.name = name;
        this.priority = priority;
        this.completed = false;
    }



    @PrePersist
    public void setMade_at() {
        this.made_at = LocalDateTime.now();
    }


    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public Long getPriority() {return priority;}
    public void setPriority(Long priority) {this.priority = priority;}

    public boolean getCompleted() {return completed;}
    public void setCompleted(boolean completed) {this.completed = completed;}

    public LocalDateTime getMade_at() {return made_at;}
    public void setMade_at(LocalDateTime made_at) {this.made_at = made_at;}

    public LocalDateTime getCompleted_at() {return completed_at;}
    public void setCompleted_at(LocalDateTime completed_at) {this.completed_at = completed_at;}
}

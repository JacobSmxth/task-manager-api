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

    private String category;


    @NotNull
    @Min(value = 1, message = "Please make sure priority is between 1-10")
    @Max(value = 10, message = "please make sure priority is between 1-10")
    private Long priority;

    private boolean completed;

    private LocalDateTime madeAt;

    private LocalDateTime completedAt;

    private LocalDateTime deletedAt;

    public Task() {}

    public Task(String name, String category, Long priority) {
        this.name = name;
        this.category = category;
        this.priority = priority;
        this.completed = false;
    }



    @PrePersist
    public void setMade_at() {
        this.madeAt = LocalDateTime.now();
    }


    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getName() {return name;}
    public void setName(String name) {this.name = name;}

    public String getCategory() {return category;}
    public void setCategory(String category) {this.category = category;}

    public Long getPriority() {return priority;}
    public void setPriority(Long priority) {this.priority = priority;}

    public boolean getCompleted() {return completed;}
    public void setCompleted(boolean completed) {this.completed = completed;}

    public LocalDateTime getMadeAt() {return madeAt;}
    public void setMadeAt(LocalDateTime madeAt) {this.madeAt = madeAt;}

    public LocalDateTime getCompleted_at() {return completedAt;}
    public void setCompletedAt(LocalDateTime completedAt) {this.completedAt = completedAt;}

    public LocalDateTime getDeleted_at() {return deletedAt;}
    public void setDeletedAt(LocalDateTime deletedAt) {this.deletedAt = deletedAt;}
}

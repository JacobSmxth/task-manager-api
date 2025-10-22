package dev.jsmitty.taskmanageragain.dto;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class TaskUpdateDTO {

    @NotBlank(message = "Name can't be blank")
    private String name;

    private String category;

    @Min(value = 1)
    @Max(value = 10)
    private Long priority;

    public String getName() {return name;};
    public void setName(String name) {this.name = name;}

    public String getCategory() {return category;}
    public void setCategory(String category) {this.category = category;}

    public Long getPriority() {return priority;}
    public void setPriority(Long priority) {this.priority = priority;}

}

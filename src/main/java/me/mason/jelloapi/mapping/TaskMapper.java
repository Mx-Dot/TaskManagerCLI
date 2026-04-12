package me.mason.jelloapi.mapping;

import me.mason.jelloapi.dto.task.TaskResponse;
import me.mason.jelloapi.model.Task;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {

    public TaskResponse toResponse(Task task) {
        return new TaskResponse(
                task.getId(),
                task.getName(),
                task.getCompleted()
        );
    }
}

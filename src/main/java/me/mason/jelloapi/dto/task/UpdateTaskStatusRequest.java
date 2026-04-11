package me.mason.jelloapi.dto.task;

import jakarta.validation.constraints.NotNull;

public record UpdateTaskStatusRequest(
        @NotNull(message = "Status cannot be null")
        Boolean completed
) {
}

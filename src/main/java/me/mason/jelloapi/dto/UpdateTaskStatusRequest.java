package me.mason.jelloapi.dto;

import jakarta.validation.constraints.NotNull;

public record UpdateTaskStatusRequest(
        @NotNull(message = "Status cannot be null")
        Boolean completed
) {
}

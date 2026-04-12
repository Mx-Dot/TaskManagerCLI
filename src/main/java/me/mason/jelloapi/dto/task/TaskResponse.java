package me.mason.jelloapi.dto.task;

public record TaskResponse(
        Long id,
        String name,
        boolean completed
) {
}

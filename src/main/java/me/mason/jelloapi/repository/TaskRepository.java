package me.mason.jelloapi.repository;

import me.mason.jelloapi.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    boolean existsByNameIgnoreCase(String name);

    Optional<Task> findByNameIgnoreCase(String name);
}

package me.mason.jelloapi.repository;

import me.mason.jelloapi.model.AppUser;
import me.mason.jelloapi.model.Task;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    boolean existsByUserAndNameIgnoreCase(AppUser user, String name);

    List<Task> findAllByUser(AppUser user);

    Optional<Task> findByUserAndId(AppUser user, Long id);
}

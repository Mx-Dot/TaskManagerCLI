package me.mason.jelloapi.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Objects;

@Entity
@Table(name = "task")
public class Task {

    @Getter
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Setter
    @Getter
    @Column(nullable = false, unique = true)
    private String name;

    @Setter
    @Getter
    @Column(nullable = false)
    private Boolean completed;

    @Getter
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    private AppUser user;

    protected Task() {
    }

    public Task(String name, AppUser user) {
        this.name = name;
        this.completed = false;
        this.user = user;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Task task)) return false;
        return Objects.equals(id, task.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, completed);
    }

    @Override
    public String toString() {
        return "Task{" + "id=" + id + ", name='" + name + '\'' + ", isCompleted=" + completed + '}';
    }
}

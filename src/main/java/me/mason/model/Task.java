package me.mason.model;

public record Task(int id, String name, boolean done) {

    @Override
    public String toString() {
        return id + ". "  + name + (done ? "[✓]" : "[ ]");
    }
}

package org.example.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Task {

    private String name;
    private String description;
    private LocalDate date;
    private StatusTask status;

    protected final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public Task(String name, String description) {
        this.name = name;
        this.description = description;
        this.date = LocalDate.parse(LocalDate.now().format(formatter), formatter);
        this.status = StatusTask.Peding;
    }

    @Override
    public String toString() {
        return "name='" + name + '\'' +
                ", description='" + description + '\'' +
                ", date=" + date +
                ", status=" + status;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public StatusTask getStatus() {
        return status;
    }

    public void setStatus(StatusTask status) {
        this.status = status;
    }
}

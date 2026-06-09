package com.warehouse.model;

import java.time.LocalDateTime;
import java.util.List;

public class AssemblyTask {
    private User user;
    private Box box;
    private List<TaskItem> items;
    private int priority;
    private LocalDateTime date;
    private String typeRoot;
    private TaskStatus status;
    private int sector;

    public AssemblyTask(List<TaskItem> items, int priority, LocalDateTime date, String typeRoot,  int sector) {
        this.items = items;
        this.priority = priority;
        this.date = date;
        this.typeRoot = typeRoot;
        this.status = TaskStatus.NEW;
        this.sector = sector;
    }

    public List<TaskItem> getItems() { return items; }
    public int getPriority() { return priority; }
    public LocalDateTime getDate() { return date; }
    public String getTypeRoot() { return typeRoot; }
    public TaskStatus getStatus() { return status; }
    public User getUser() { return user; }
    public Box getBox() { return box; }

    public int getSector() {
        return sector;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public void setBox(Box box) {
        this.box = box;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }

    public void setSector(int sector) {
        this.sector = sector;
    }
}


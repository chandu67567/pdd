package com.simats.ewp2;
public class Task {
    private String title;
    private String time;
    private String date;
    private TaskStatus status;

    public enum TaskStatus {
        COMPLETED,
        INCOMPLETE,
        ACTIVE
    }

    public Task(String title, String time, String date, TaskStatus status) {
        this.title = title;
        this.time = time;
        this.date = date;
        this.status = status;
    }

    // Getters
    public String getTitle() {
        return title;
    }

    public String getTime() {
        return time;
    }

    public String getDate() {
        return date;
    }

    public TaskStatus getStatus() {
        return status;
    }

    // Setters
    public void setTitle(String title) {
        this.title = title;
    }

    public void setTime(String time) {
        this.time = time;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public void setStatus(TaskStatus status) {
        this.status = status;
    }
}
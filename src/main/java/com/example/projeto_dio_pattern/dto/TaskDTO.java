package com.example.projeto_dio_pattern.dto;

public class TaskDTO {
    private Long id;
    private String title;
    private String description;
    private boolean status;
    private String category;

    public TaskDTO() {
    }

    public TaskDTO(Long id, String title, String description, boolean status, String category) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.category = category;
    }

    public TaskDTO(String title, String description, boolean status, String category) {
        this.title = title;
        this.description = description;
        this.status = status;
        this.category = category;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }
}
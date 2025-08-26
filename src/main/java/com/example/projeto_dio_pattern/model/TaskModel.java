package com.example.projeto_dio_pattern.model;

import jakarta.persistence.*;

@Entity
@Table(name = "tasks")
public class TaskModel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String title;
    @Column(length = 1000)
    private String description;
    @Column(nullable = false)
    private boolean status;
    @Column(nullable = false)
    private String category;

    public TaskModel(Long id, String title, String description, boolean status, String category) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.status = status;
        this.category = category;
    }

    public TaskModel() {
    }

    public TaskModel(String title, String description, boolean status, String category) {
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

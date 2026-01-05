package com.example.TodoApplication.Entity;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class TodoEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    //@JsonProperty("description")
    private String description;
    private String title;
    private boolean completed;
    
    public void setId(Long id) {
        this.id = id;
    }
    public void setDesc(String description) {
        this.description = description;
    }
    public void setTitle(String title) {
        this.title = title;
    }
    public void setCompleted(boolean completed) {
        this.completed = completed;
    }
    public Long getId() {
        return id;
    }
    public String getDesc() {
        return description;
    }
    public String getTitle() {
        return title;
    }
    public boolean isCompleted() {
        return completed;
    }

    public TodoEntity() {

    }

    public TodoEntity(String title, String description, boolean completed) {
    this.title = title;
    this.description = description;
    this.completed = completed;
    }



}
